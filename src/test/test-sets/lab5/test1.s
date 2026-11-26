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
  addi sp, sp, -16
  la a5, x
  lw a5, 0(a5)
  sw a5, 12(sp)
  la a5, y
  lw a5, 0(a5)
  sw a5, 8(sp)
  j .L2
.L4:
  lw a4, 12(sp)
  lw a5, 8(sp)
  ble a4, a5, .L3
  lw a4, 12(sp)
  lw a5, 8(sp)
  sub a5, a4, a5
  sw a5, 12(sp)
  j .L2
.L3:
  lw a4, 8(sp)
  lw a5, 12(sp)
  sub a5, a4, a5
  sw a5, 8(sp)
.L2:
  lw a5, 8(sp)
  bne a5, zero, .L4
  lw a5, 12(sp)
  sw a5, 4(sp)
  lw a5, 4(sp)
  mv a0, a5
  addi sp, sp, 16
  li a7, 93
  ecall