  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -16
  li a5, 6
  sw a5, 0(sp)
  sw zero, 12(sp)
  sw zero, 8(sp)
  j .L2
.L8:
  lw a5, 8(sp)
  sw a5, 4(sp)
  j .L3
.L7:
  lw a5, 0(sp)
  addi a5, a5, -1
  lw a4, 4(sp)
  beq a4, a5, .L10
  lw a5, 4(sp)
  andi a5, a5, 1
  bne a5, zero, .L6
  lw a5, 4(sp)
  addi a5, a5, 1
  sw a5, 4(sp)
  j .L3
.L6:
  lw a5, 12(sp)
  addi a5, a5, 1
  sw a5, 12(sp)
  lw a5, 4(sp)
  addi a5, a5, 1
  sw a5, 4(sp)
.L3:
  lw a4, 4(sp)
  lw a5, 0(sp)
  blt a4, a5, .L7
  j .L5
.L10:
  nop
.L5:
  lw a5, 8(sp)
  addi a5, a5, 1
  sw a5, 8(sp)
.L2:
  lw a4, 8(sp)
  lw a5, 0(sp)
  blt a4, a5, .L8
  lw a5, 12(sp)
  mv a0, a5
  addi sp, sp, 16
  li a7, 93
  ecall