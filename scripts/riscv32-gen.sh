#!/usr/bin/env bash
set -euo pipefail

if [ "$#" -eq 0 ]; then
    echo "usage: bash riscv32-gen.sh <file1.sy> [file2.sy ...]" >&2
    exit 1
fi

find_riscv_gcc() {
    if command -v riscv64-linux-gnu-gcc >/dev/null 2>&1; then
        command -v riscv64-linux-gnu-gcc
        return
    fi

    echo "error: riscv64-linux-gnu-gcc not found" >&2
    exit 1
}

normalize_riscv_asm() {
    local asm_file="$1"

    sed -E -i \
        -e 's/\t/  /g' \
        -e '/^[[:space:]]*\.file[[:space:]]/d' \
        -e '/^[[:space:]]*\.option[[:space:]]/d' \
        -e '/^[[:space:]]*\.attribute[[:space:]]/d' \
        -e '/^[[:space:]]*\.ident[[:space:]]/d' \
        -e '/^[[:space:]]*\.type[[:space:]]/d' \
        -e '/^[[:space:]]*\.size[[:space:]]/d' \
        -e '/^[[:space:]]*\.align[[:space:]]/d' \
        -e 's/^[[:space:]]*\.section[[:space:]]+\.s?rodata.*$/.data/' \
        -e 's/^[[:space:]]*\.section[[:space:]]+\.sbss.*$/.data/' \
        -e 's/^[[:space:]]*\.section[[:space:]]+\.bss.*$/.data/' \
        -e '/^[[:space:]]*\.section[[:space:]]+\.note\.GNU-stack.*$/d' \
        -e '/^[[:space:]]*\.addrsig.*$/d' \
        -e '/^[[:space:]]*\.cfi_/d' \
        -e 's/^[[:space:]]*\.zero[[:space:]]+4[[:space:]]*$/.word 0/' \
        -e 's/,([[:alnum:]%._(-])/, \1/g' \
        -e 's/[[:space:]]+$//' \
        "$asm_file"

    perl -0pi -e '
        s/^\s*\.globl\s+(?!main\b)[^\n]*\n//mg;
        s/\A(?:\s*\.text\s*\n)+(?=\s*\.data)//;
        s/^\s*lui\s+([[:alnum:]]+),\s*%hi\(([A-Za-z_][A-Za-z0-9_]*)\)\s*\n\s*(lw|sw)\s+([^,\n]+),\s*%lo\(\2\)\(\1\)\s*$/  la $1, $2\n  $3 $4, 0($1)/mg;
        s/^main:\s*$/  .globl main\nmain:\nmainEntry:/m;
        s/^\s*(?:jr\s+ra|ret)\s*$/  li a7, 93\n  ecall/mg;
        s/^[ \t]+//mg;
        s/^(?!$)(?![^\n]*:\s*$)([^\n]+)$/  $1/mg;
        s/^  ([^ \n]+)  +/  $1 /mg;
        s/\n{3,}/\n\n/g;
    ' "$asm_file"
}

RISCV_GCC="$(find_riscv_gcc)"

for f in "$@"; do
    c_file="${f%.sy}.c"
    s_file="${f%.sy}.s"
    cp "$f" "$c_file"
    "$RISCV_GCC" -w -S -O0 -g0 -march=rv32im -mabi=ilp32 \
        -fomit-frame-pointer -fno-pic -fno-asynchronous-unwind-tables \
        -fno-unwind-tables -fno-ident -fno-stack-protector \
        "$c_file" -o "$s_file"
    normalize_riscv_asm "$s_file"
    rm -f "$c_file"
    echo "generated $s_file"
done
