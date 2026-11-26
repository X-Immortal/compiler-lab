  .text
  .section .sdata,"aw"
limit:
  .word 10
  .text
  .globl main
main:
mainEntry:
  addi sp, sp, -16
  sw zero, 12(sp)
  sw zero, 8(sp)
  j .L2
.L5:
  lw a4, 8(sp)
  lw a5, 12(sp)
  add a5, a4, a5
  sw a5, 8(sp)
  lw a4, 8(sp)
  li a5, 15
  ble a4, a5, .L3
  lw a5, 8(sp)
  j .L4
.L3:
  lw a5, 12(sp)
  addi a5, a5, 1
  sw a5, 12(sp)
.L2:
  la a5, limit
  lw a5, 0(a5)
  lw a4, 12(sp)
  blt a4, a5, .L5
  li a5, 100
.L4:
  mv a0, a5
  addi sp, sp, 16
  li a7, 93
  ecall