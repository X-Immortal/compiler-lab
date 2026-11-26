#!/usr/bin/env bash
set -euo pipefail

usage() {
    cat >&2 <<'EOF'
usage: bash llvm-opt-gen.sh <constprop|unused|deadcode|all> <file1.sy|file1.ll> [file2.sy|file2.ll ...]

Generates optimized LLVM IR expected files:
  file.sy -> file.ll
  file.ll -> file.opt.ll

constprop: constant propagation style optimization
unused:    unused local/dead instruction elimination style optimization
deadcode:  mixed constant propagation, CFG simplification, and DCE
all:       repeated mixed optimization, close to the final Lab6 pipeline
EOF
    exit 1
}

if [ "$#" -lt 2 ]; then
    usage
fi

mode="$1"
shift

constprop_passes=(-sccp)
unused_passes=(-mem2reg -dce -adce)
deadcode_passes=(-simplifycfg -adce -dce -simplifycfg)

case "$mode" in
    constprop)
        passes=("${constprop_passes[@]}")
        ;;
    unused)
        passes=("${constprop_passes[@]}" "${unused_passes[@]}")
        ;;
    deadcode)
        passes=("${constprop_passes[@]}" "${unused_passes[@]}" "${deadcode_passes[@]}")
        ;;
    all)
        passes=(
            "${constprop_passes[@]}" "${unused_passes[@]}" "${deadcode_passes[@]}"
            "${constprop_passes[@]}" "${unused_passes[@]}" "${deadcode_passes[@]}"
            "${constprop_passes[@]}" "${unused_passes[@]}" "${deadcode_passes[@]}"
        )
        ;;
    *)
        usage
        ;;
esac

normalize_llvm_ir() {
    local ll_file="$1"

    sed -E -i \
        -e "s#^; ModuleID = '.*'#; ModuleID = 'module'#" \
        -e 's#^source_filename = ".*"#source_filename = "module"#' \
        -e '/^; Function Attrs: /d' \
        -e '/^target datalayout = /d' \
        -e '/^target triple = /d' \
        -e '/^attributes #[0-9]+ = /d' \
        -e '/^!llvm\.module\.flags = /d' \
        -e '/^!llvm\.ident = /d' \
        -e '/^![0-9]+ = /d' \
        -e 's/\bdso_local //g' \
        -e 's/\bnoundef //g' \
        -e 's/\bnsw\b//g' \
        -e 's/\bnuw\b//g' \
        -e 's/ #[0-9]+ \{/{/g' \
        -e 's/, align [0-9]+//g' \
        -e 's/, !llvm\.loop ![0-9]+//g' \
        -e 's/[[:space:]]+$//' \
        "$ll_file"

    perl -0pi -e '
        s/\)\{/) {/g;
        s/:  +;/: ;/g;
        s/ = ([[:alpha:]\.]+) {2,}/ = $1 /g;
        s/\n{3,}/\n\n/g;
    ' "$ll_file"
}

make_unoptimized_ir() {
    local input="$1"
    local output="$2"
    local c_file

    c_file="${input%.sy}.c"
    cp "$input" "$c_file"
    clang -w -S -emit-llvm -fno-discard-value-names -O0 -g0 \
        -Xclang -disable-O0-optnone \
        "$c_file" -o "$output"
    rm -f "$c_file"
}

for input in "$@"; do
    if [ ! -f "$input" ]; then
        echo "error: file not found: $input" >&2
        exit 1
    fi

    case "$input" in
        *.sy)
            raw_ll="${input%.sy}.unopt.ll"
            output="${input%.sy}.ll"
            make_unoptimized_ir "$input" "$raw_ll"
            ;;
        *.ll)
            raw_ll="$input"
            output="${input%.ll}.opt.ll"
            ;;
        *)
            echo "error: unsupported input file: $input" >&2
            exit 1
            ;;
    esac

    opt -S "${passes[@]}" "$raw_ll" -o "$output"
    normalize_llvm_ir "$output"
    if [ "$raw_ll" != "$input" ]; then
        rm -f "$raw_ll"
    fi
    echo "generated $output"
done
