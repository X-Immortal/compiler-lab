  .data
g1:
  .word 3
g2:
  .word 7
g3:
  .word 11
  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -16
  li a5, 3
  slli a5, a5, 1
  sw a5, 12(sp)
  li a5, 7
  andi a5, a5, 3
  lw a4, 12(sp)
  add a5, a4, a5
  sw a5, 12(sp)
  li a5, 11
  addi a5, a5, -8
  lw a4, 12(sp)
  mul a5, a4, a5
  sw a5, 12(sp)
  lw a4, 12(sp)
  li a5, 3
  div a4, a4, a5
  li a5, 7
  add a5, a4, a5
  sw a5, 8(sp)
  lw a5, 8(sp)
  slli a5, a5, 2
  sw a5, 4(sp)
  li a5, 3
  addi a5, a5, 15
  lw a4, 4(sp)
  sub a5, a4, a5
  sw a5, 4(sp)
  li a5, 7
  addi a4, a5, 1
  lw a3, 4(sp)
  li a5, 6
  rem a5, a3, a5
  mul a5, a4, a5
  sw a5, 0(sp)
  li a5, 11
  slli a5, a5, 1
  lw a4, 8(sp)
  rem a5, a4, a5
  slli a5, a5, 1
  lw a4, 0(sp)
  add a5, a4, a5
  sw a5, 0(sp)
  li a5, 3
  addi a5, a5, 1
  lw a4, 0(sp)
  div a5, a4, a5
  sw a5, 0(sp)
  lw a4, 0(sp)
  li a5, 3
  rem a4, a4, a5
  lw a5, 12(sp)
  mul a4, a4, a5
  lw a5, 4(sp)
  mul a5, a4, a5
  slli a3, a5, 1
  li a4, 7
  mv a5, a4
  slli a5, a5, 2
  add a4, a5, a4
  lw a5, 8(sp)
  add a5, a4, a5
  sub a5, a3, a5
  mv a0, a5
  addi sp, sp, 16
  li a7, 93
  ecall