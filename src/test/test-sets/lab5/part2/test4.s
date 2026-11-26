  .data
gc1:
  .word 2
gc2:
  .word 5
gc3:
  .word 7
  .section .sdata,"aw"
g1:
  .word 3
g2:
  .word 11
g3:
  .word 13
g4:
  .word 17
  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -144
  li a4, 2
  mv a5, a4
  slli a5, a5, 1
  add a4, a5, a4
  la a5, g1
  lw a5, 0(a5)
  add a5, a4, a5
  sw a5, 140(sp)
  la a5, g2
  lw a4, 0(a5)
  li a5, 6
  rem a4, a4, a5
  li a5, 5
  mul a5, a4, a5
  sw a5, 136(sp)
  lw a5, 140(sp)
  slli a5, a5, 3
  sw a5, 132(sp)
  la a5, g3
  lw a4, 0(a5)
  lw a5, 136(sp)
  add a5, a4, a5
  srai a4, a5, 31
  andi a4, a4, 3
  add a5, a4, a5
  srai a5, a5, 2
  sw a5, 128(sp)
  la a5, g4
  lw a5, 0(a5)
  lw a4, 132(sp)
  sub a5, a4, a5
  sw a5, 124(sp)
  lw a4, 124(sp)
  srai a5, a4, 31
  srli a5, a5, 25
  add a4, a4, a5
  andi a4, a4, 127
  sub a5, a4, a5
  mv a4, a5
  lw a5, 140(sp)
  add a5, a5, a4
  sw a5, 120(sp)
  li a4, 5
  mv a5, a4
  slli a5, a5, 1
  add a4, a5, a4
  lw a5, 120(sp)
  srai a3, a5, 31
  andi a3, a3, 7
  add a5, a3, a5
  srai a5, a5, 3
  neg a5, a5
  add a5, a4, a5
  sw a5, 116(sp)
  lw a5, 116(sp)
  neg a4, a5
  la a5, g1
  lw a3, 0(a5)
  li a5, 2
  add a5, a3, a5
  mul a5, a4, a5
  sw a5, 112(sp)
  la a5, g2
  lw a5, 0(a5)
  slli a5, a5, 1
  lw a4, 112(sp)
  add a5, a4, a5
  sw a5, 108(sp)
  lw a4, 108(sp)
  li a5, 20
  rem a4, a4, a5
  mv a5, a4
  slli a5, a5, 1
  add a5, a5, a4
  sw a5, 104(sp)
  lw a5, 104(sp)
  slli a5, a5, 2
  addi a5, a5, 3
  sw a5, 100(sp)
  la a5, g3
  lw a4, 0(a5)
  mv a5, a4
  slli a5, a5, 2
  add a4, a5, a4
  lw a3, 100(sp)
  li a5, -7
  div a5, a3, a5
  add a4, a4, a5
  lw a3, 124(sp)
  li a5, 10
  rem a5, a3, a5
  slli a5, a5, 1
  add a5, a4, a5
  sw a5, 96(sp)
  li a5, 2
  lw a4, 96(sp)
  mul a5, a4, a5
  sw a5, 92(sp)
  lw a5, 92(sp)
  slli a5, a5, 1
  addi a5, a5, 31
  sw a5, 88(sp)
  lw a4, 88(sp)
  li a5, 50
  rem a4, a4, a5
  li a5, 7
  add a4, a4, a5
  srai a5, a4, 31
  srli a5, a5, 27
  add a4, a4, a5
  andi a4, a4, 31
  sub a5, a4, a5
  mv a4, a5
  mv a5, a4
  slli a5, a5, 1
  add a5, a5, a4
  sw a5, 84(sp)
  lw a5, 84(sp)
  slli a5, a5, 3
  addi a5, a5, -17
  sw a5, 80(sp)
  lw a4, 80(sp)
  li a5, 10
  div a4, a4, a5
  lw a3, 136(sp)
  li a5, 7
  rem a5, a3, a5
  add a5, a4, a5
  sw a5, 76(sp)
  lw a5, 76(sp)
  slli a4, a5, 2
  li a5, 97
  rem a5, a4, a5
  sw a5, 72(sp)
  li a4, 7
  lw a5, 72(sp)
  mul a3, a4, a5
  la a5, g4
  lw a4, 0(a5)
  li a5, 6
  rem a4, a4, a5
  mv a5, a4
  slli a5, a5, 2
  add a5, a5, a4
  add a5, a3, a5
  sw a5, 68(sp)
  lw a4, 68(sp)
  srai a5, a4, 31
  srli a5, a5, 24
  add a4, a4, a5
  andi a4, a4, 255
  sub a5, a4, a5
  addi a5, a5, 1
  sw a5, 64(sp)
  lw a5, 64(sp)
  slli a5, a5, 1
  addi a4, a5, 1
  li a5, 3
  div a5, a4, a5
  sw a5, 60(sp)
  lw a4, 60(sp)
  li a5, 50
  rem a4, a4, a5
  mv a5, a4
  slli a5, a5, 1
  add a4, a5, a4
  la a5, g1
  lw a5, 0(a5)
  slli a5, a5, 4
  add a5, a4, a5
  sw a5, 56(sp)
  lw a4, 56(sp)
  lw a5, 112(sp)
  add a5, a4, a5
  sw a5, 52(sp)
  lw a5, 52(sp)
  slli a5, a5, 3
  addi a5, a5, -255
  sw a5, 48(sp)
  lw a4, 48(sp)
  li a5, 100
  rem a4, a4, a5
  mv a5, a4
  slli a5, a5, 2
  add a5, a5, a4
  addi a5, a5, 26
  sw a5, 44(sp)
  lw a4, 44(sp)
  mv a5, a4
  slli a5, a5, 2
  add a5, a5, a4
  sw a5, 40(sp)
  la a5, g2
  lw a5, 0(a5)
  slli a5, a5, 1
  lw a4, 40(sp)
  sub a5, a4, a5
  sw a5, 36(sp)
  li a4, 5
  li a5, 3
  rem a5, a4, a5
  addi a5, a5, 2
  lw a4, 36(sp)
  div a5, a4, a5
  sw a5, 32(sp)
  lw a4, 140(sp)
  lw a5, 108(sp)
  add a4, a4, a5
  lw a5, 68(sp)
  add a4, a4, a5
  li a5, 97
  rem a5, a4, a5
  sw a5, 28(sp)
  lw a5, 28(sp)
  slli a4, a5, 2
  li a5, 13
  rem a5, a4, a5
  addi a5, a5, 34
  sw a5, 24(sp)
  lw a4, 32(sp)
  li a5, 50
  rem a4, a4, a5
  mv a5, a4
  slli a5, a5, 1
  add a5, a5, a4
  sw a5, 20(sp)
  lw a4, 24(sp)
  mv a5, a4
  slli a5, a5, 3
  sub a5, a5, a4
  lw a4, 20(sp)
  add a5, a4, a5
  sw a5, 16(sp)
  lw a5, 16(sp)
  addi a5, a5, 256
  sw a5, 16(sp)
  lw a5, 16(sp)
  slli a5, a5, 1
  addi a5, a5, 3
  sw a5, 12(sp)
  lw a4, 12(sp)
  li a5, 1000
  rem a5, a4, a5
  slli a5, a5, 1
  sw a5, 8(sp)
  li a4, 2
  li a5, 5
  add a4, a4, a5
  li a5, 7
  add a4, a4, a5
  la a5, g1
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, g2
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, g3
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, g4
  lw a5, 0(a5)
  add a4, a4, a5
  lw a5, 140(sp)
  add a4, a4, a5
  lw a5, 136(sp)
  add a4, a4, a5
  lw a5, 132(sp)
  add a4, a4, a5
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
  add a4, a4, a5
  lw a5, 96(sp)
  add a4, a4, a5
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
  add a4, a4, a5
  lw a5, 56(sp)
  add a4, a4, a5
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
  add a4, a4, a5
  lw a5, 16(sp)
  add a4, a4, a5
  lw a5, 12(sp)
  add a4, a4, a5
  lw a5, 8(sp)
  add a5, a4, a5
  mv a0, a5
  addi sp, sp, 144
  li a7, 93
  ecall