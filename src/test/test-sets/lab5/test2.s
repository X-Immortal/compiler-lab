  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -64
  sw zero, 60(sp)
  li a5, 2
  sw a5, 56(sp)
  li a5, 50
  sw a5, 12(sp)
  sw zero, 52(sp)
  sw zero, 48(sp)
  li a5, 1
  sw a5, 44(sp)
  li a5, 1
  sw a5, 40(sp)
  sw zero, 36(sp)
  li a5, 1
  sw a5, 32(sp)
  li a5, 5
  sw a5, 8(sp)
  li a5, 1
  sw a5, 28(sp)
  j .L2
.L9:
  li a5, 1
  sw a5, 24(sp)
  li a5, 2
  sw a5, 20(sp)
  j .L3
.L6:
  lw a4, 56(sp)
  lw a5, 20(sp)
  rem a5, a4, a5
  bne a5, zero, .L4
  sw zero, 24(sp)
  j .L5
.L4:
  lw a5, 20(sp)
  addi a5, a5, 1
  sw a5, 20(sp)
.L3:
  lw a5, 20(sp)
  mul a5, a5, a5
  lw a4, 56(sp)
  bge a4, a5, .L6
.L5:
  lw a4, 24(sp)
  li a5, 1
  bne a4, a5, .L7
  lw a4, 52(sp)
  lw a5, 56(sp)
  add a5, a4, a5
  sw a5, 52(sp)
  lw a4, 56(sp)
  li a5, 10
  ble a4, a5, .L8
  lw a5, 60(sp)
  addi a5, a5, 1
  sw a5, 60(sp)
  j .L8
.L7:
  lw a5, 60(sp)
  addi a5, a5, -1
  sw a5, 60(sp)
.L8:
  lw a5, 56(sp)
  addi a5, a5, 1
  sw a5, 56(sp)
.L2:
  lw a4, 56(sp)
  lw a5, 12(sp)
  blt a4, a5, .L9
  j .L10
.L13:
  lw a5, 48(sp)
  andi a5, a5, 1
  bne a5, zero, .L11
  lw a4, 36(sp)
  lw a5, 48(sp)
  add a5, a4, a5
  sw a5, 36(sp)
  j .L12
.L11:
  lw a5, 48(sp)
  srli a4, a5, 31
  add a5, a4, a5
  srai a5, a5, 1
  neg a5, a5
  mv a4, a5
  lw a5, 36(sp)
  add a5, a5, a4
  sw a5, 36(sp)
.L12:
  lw a4, 48(sp)
  lw a5, 44(sp)
  add a5, a4, a5
  sw a5, 4(sp)
  lw a5, 44(sp)
  sw a5, 48(sp)
  lw a5, 4(sp)
  sw a5, 44(sp)
  lw a5, 40(sp)
  addi a5, a5, 1
  sw a5, 40(sp)
.L10:
  lw a4, 40(sp)
  li a5, 14
  ble a4, a5, .L13
  j .L14
.L16:
  lw a4, 32(sp)
  lw a5, 28(sp)
  mul a5, a4, a5
  sw a5, 32(sp)
  lw a5, 28(sp)
  andi a5, a5, 1
  bne a5, zero, .L15
  lw a5, 28(sp)
  addi a5, a5, 2
  sw a5, 28(sp)
  j .L14
.L15:
  lw a5, 28(sp)
  addi a5, a5, 1
  sw a5, 28(sp)
.L14:
  lw a4, 28(sp)
  lw a5, 8(sp)
  ble a4, a5, .L16
  sw zero, 16(sp)
  lw a4, 52(sp)
  lw a5, 36(sp)
  ble a4, a5, .L17
  lw a4, 32(sp)
  lw a5, 60(sp)
  sub a5, a4, a5
  sw a5, 16(sp)
  j .L20
.L17:
  lw a4, 52(sp)
  lw a5, 36(sp)
  bge a4, a5, .L19
  lw a4, 32(sp)
  lw a5, 60(sp)
  add a5, a4, a5
  sw a5, 16(sp)
  j .L20
.L19:
  lw a5, 60(sp)
  slli a5, a5, 1
  sw a5, 16(sp)
  j .L20
.L23:
  lw a4, 16(sp)
  li a5, 3
  rem a5, a4, a5
  bne a5, zero, .L21
  lw a5, 16(sp)
  srli a4, a5, 31
  add a5, a4, a5
  srai a5, a5, 1
  sw a5, 16(sp)
  j .L20
.L21:
  lw a4, 16(sp)
  srai a5, a4, 31
  srli a5, a5, 30
  add a4, a4, a5
  andi a4, a4, 3
  sub a5, a4, a5
  mv a4, a5
  li a5, 1
  bne a4, a5, .L22
  lw a5, 16(sp)
  addi a5, a5, -5
  sw a5, 16(sp)
  j .L20
.L22:
  lw a5, 16(sp)
  addi a5, a5, -1
  sw a5, 16(sp)
.L20:
  lw a5, 16(sp)
  bgt a5, zero, .L23
  lw a5, 16(sp)
  mv a0, a5
  addi sp, sp, 64
  li a7, 93
  ecall