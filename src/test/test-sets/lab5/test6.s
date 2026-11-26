  .text
  .section .sdata,"aw"
x:
  .word 56
y:
  .word 98
  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -32
  la a5, x
  lw a5, 0(a5)
  sw a5, 28(sp)
  la a5, y
  lw a5, 0(a5)
  sw a5, 24(sp)
  sw zero, 20(sp)
  sw zero, 16(sp)
  j .L2
.L4:
  lw a4, 28(sp)
  lw a5, 24(sp)
  ble a4, a5, .L3
  lw a4, 28(sp)
  lw a5, 24(sp)
  sub a5, a4, a5
  sw a5, 28(sp)
  lw a5, 20(sp)
  addi a5, a5, 1
  sw a5, 20(sp)
  j .L2
.L3:
  lw a4, 24(sp)
  lw a5, 28(sp)
  sub a5, a4, a5
  sw a5, 24(sp)
  lw a5, 16(sp)
  addi a5, a5, 1
  sw a5, 16(sp)
.L2:
  lw a5, 24(sp)
  bne a5, zero, .L4
  lw a5, 28(sp)
  sw a5, 12(sp)
  lw a4, 12(sp)
  lw a5, 20(sp)
  add a4, a4, a5
  lw a5, 16(sp)
  sub a5, a4, a5
  mv a0, a5
  addi sp, sp, 32
  li a7, 93
  ecall