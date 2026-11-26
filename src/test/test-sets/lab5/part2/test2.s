  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -16
  li a5, -2147483648
  xori a5, a5, -1
  sw a5, 12(sp)
  li a5, -2147483648
  sw a5, 8(sp)
  lw a4, 12(sp)
  lw a5, 8(sp)
  add a5, a4, a5
  mv a0, a5
  addi sp, sp, 16
  li a7, 93
  ecall