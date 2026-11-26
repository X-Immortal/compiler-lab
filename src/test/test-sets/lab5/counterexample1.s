  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -80
  li a5, 1
  sw a5, 76(sp)
  li a5, 2
  sw a5, 72(sp)
  li a5, 3
  sw a5, 68(sp)
  li a5, 4
  sw a5, 64(sp)
  li a5, 5
  sw a5, 60(sp)
  li a5, 6
  sw a5, 56(sp)
  li a5, 7
  sw a5, 52(sp)
  li a5, 8
  sw a5, 48(sp)
  li a5, 9
  sw a5, 44(sp)
  li a5, 10
  sw a5, 40(sp)
  li a5, 11
  sw a5, 36(sp)
  li a5, 12
  sw a5, 32(sp)
  li a5, 13
  sw a5, 28(sp)
  li a5, 14
  sw a5, 24(sp)
  li a5, 15
  sw a5, 20(sp)
  li a5, 16
  sw a5, 16(sp)
  li a5, 17
  sw a5, 12(sp)
  li a5, 18
  sw a5, 8(sp)
  li a5, 19
  sw a5, 4(sp)
  li a5, 123
  sw a5, 0(sp)
  lw a5, 0(sp)
  mv a0, a5
  addi sp, sp, 80
  li a7, 93
  ecall