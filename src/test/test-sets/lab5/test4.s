  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -48
  li a5, 15
  sw a5, 32(sp)
  li a5, 3
  sw a5, 28(sp)
  lw a4, 32(sp)
  lw a5, 28(sp)
  add a5, a4, a5
  sw a5, 24(sp)
  lw a4, 32(sp)
  lw a5, 28(sp)
  sub a5, a4, a5
  sw a5, 20(sp)
  lw a4, 32(sp)
  lw a5, 28(sp)
  mul a5, a4, a5
  sw a5, 16(sp)
  lw a4, 32(sp)
  lw a5, 28(sp)
  div a5, a4, a5
  sw a5, 12(sp)
  lw a4, 32(sp)
  lw a5, 28(sp)
  rem a5, a4, a5
  sw a5, 8(sp)
  sw zero, 44(sp)
  lw a4, 32(sp)
  lw a5, 28(sp)
  ble a4, a5, .L2
  li a5, 1
  sw a5, 44(sp)
  j .L3
.L2:
  li a5, -1
  sw a5, 44(sp)
.L3:
  sw zero, 40(sp)
  sw zero, 36(sp)
  j .L4
.L5:
  lw a4, 40(sp)
  lw a5, 36(sp)
  add a5, a4, a5
  sw a5, 40(sp)
  lw a5, 36(sp)
  addi a5, a5, 1
  sw a5, 36(sp)
.L4:
  lw a4, 36(sp)
  li a5, 4
  ble a4, a5, .L5
  sw zero, 4(sp)
  lw a5, 24(sp)
  sw a5, 4(sp)
  lw a5, 4(sp)
  sw a5, 0(sp)
  lw a5, 24(sp)
  addi a4, a5, -18
  lw a5, 20(sp)
  addi a5, a5, -12
  add a4, a4, a5
  lw a5, 16(sp)
  addi a5, a5, -45
  add a4, a4, a5
  lw a5, 40(sp)
  addi a5, a5, -10
  add a4, a4, a5
  lw a5, 44(sp)
  addi a5, a5, -1
  add a5, a4, a5
  mv a0, a5
  addi sp, sp, 48
  li a7, 93
  ecall