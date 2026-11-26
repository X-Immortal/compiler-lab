  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -144
  sw zero, 140(sp)
  li a5, 5
  sw a5, 132(sp)
  sw zero, 136(sp)
  j .L2
.L3:
  li a5, 10
  sw a5, 128(sp)
  li a5, 10
  sw a5, 124(sp)
  li a5, 10
  sw a5, 120(sp)
  li a5, 10
  sw a5, 116(sp)
  li a5, 10
  sw a5, 112(sp)
  li a5, 10
  sw a5, 108(sp)
  li a5, 10
  sw a5, 104(sp)
  li a5, 10
  sw a5, 100(sp)
  li a5, 10
  sw a5, 96(sp)
  li a5, 10
  sw a5, 92(sp)
  li a5, 10
  sw a5, 88(sp)
  li a5, 10
  sw a5, 84(sp)
  li a5, 10
  sw a5, 80(sp)
  li a5, 10
  sw a5, 76(sp)
  li a5, 10
  sw a5, 72(sp)
  li a5, 10
  sw a5, 68(sp)
  li a5, 10
  sw a5, 64(sp)
  li a5, 10
  sw a5, 60(sp)
  li a5, 10
  sw a5, 56(sp)
  li a5, 10
  sw a5, 52(sp)
  li a5, 10
  sw a5, 48(sp)
  li a5, 10
  sw a5, 44(sp)
  li a5, 10
  sw a5, 40(sp)
  li a5, 10
  sw a5, 36(sp)
  li a5, 10
  sw a5, 32(sp)
  li a5, 10
  sw a5, 28(sp)
  li a5, 10
  sw a5, 24(sp)
  li a5, 10
  sw a5, 20(sp)
  li a5, 10
  sw a5, 16(sp)
  li a5, 10
  sw a5, 12(sp)
  li a5, 10
  sw a5, 8(sp)
  li a5, 10
  sw a5, 4(sp)
  lw a4, 136(sp)
  lw a5, 128(sp)
  add a4, a4, a5
  lw a5, 124(sp)
  add a4, a4, a5
  lw a5, 120(sp)
  add a4, a4, a5
  lw a5, 116(sp)
  add a4, a4, a5
  lw a5, 112(sp)
  add a4, a4, a5
  lw a5, 108(sp)
  add a4, a4, a5
  lw a5, 104(sp)
  add a4, a4, a5
  lw a5, 100(sp)
  add a5, a4, a5
  lw a4, 96(sp)
  add a5, a4, a5
  sw a5, 136(sp)
  lw a4, 136(sp)
  lw a5, 92(sp)
  add a4, a4, a5
  lw a5, 88(sp)
  add a4, a4, a5
  lw a5, 84(sp)
  add a4, a4, a5
  lw a5, 80(sp)
  add a4, a4, a5
  lw a5, 76(sp)
  add a4, a4, a5
  lw a5, 72(sp)
  add a4, a4, a5
  lw a5, 68(sp)
  add a4, a4, a5
  lw a5, 64(sp)
  add a4, a4, a5
  lw a5, 60(sp)
  add a5, a4, a5
  lw a4, 56(sp)
  add a5, a4, a5
  sw a5, 136(sp)
  lw a4, 136(sp)
  lw a5, 52(sp)
  add a4, a4, a5
  lw a5, 48(sp)
  add a4, a4, a5
  lw a5, 44(sp)
  add a4, a4, a5
  lw a5, 40(sp)
  add a4, a4, a5
  lw a5, 36(sp)
  add a4, a4, a5
  lw a5, 32(sp)
  add a4, a4, a5
  lw a5, 28(sp)
  add a4, a4, a5
  lw a5, 24(sp)
  add a4, a4, a5
  lw a5, 20(sp)
  add a5, a4, a5
  lw a4, 16(sp)
  add a5, a4, a5
  sw a5, 136(sp)
  lw a4, 136(sp)
  lw a5, 12(sp)
  add a4, a4, a5
  lw a5, 8(sp)
  add a5, a4, a5
  lw a4, 4(sp)
  add a5, a4, a5
  sw a5, 136(sp)
  lw a5, 140(sp)
  addi a5, a5, 1
  sw a5, 140(sp)
.L2:
  lw a4, 140(sp)
  lw a5, 132(sp)
  blt a4, a5, .L3
  lw a5, 136(sp)
  mv a0, a5
  addi sp, sp, 144
  li a7, 93
  ecall