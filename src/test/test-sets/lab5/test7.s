  .text
  .section .sdata,"aw"
x:
  .word 5
y:
  .word 3
  .text
  .globl main
main:
mainEntry:
  la a5, x
  lw a4, 0(a5)
  la a5, y
  lw a5, 0(a5)
  bge a4, a5, .L2
  li a5, 11
  j .L3
.L2:
  la a5, x
  lw a4, 0(a5)
  la a5, y
  lw a5, 0(a5)
  bne a4, a5, .L4
  li a5, 22
  j .L3
.L4:
  li a5, 33
.L3:
  mv a0, a5
  li a7, 93
  ecall