  .text
  .section .sdata,"aw"
x:
  .word 1
y:
  .word 2
z:
  .word 3
a:
  .word 4
b:
  .word 5
c:
  .word 6
d:
  .word 7
e:
  .word 8
f:
  .word 9
g:
  .word 10
h:
  .word 11
i:
  .word 12
j:
  .word 13
k:
  .word 14
l:
  .word 15
m:
  .word 16
n:
  .word 17
o:
  .word 18
p:
  .word 19
q:
  .word 20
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
  li a5, 20
  sw a5, 0(sp)
  la a5, x
  lw a5, 0(a5)
  addi a4, a5, 1
  la a5, x
  sw a4, 0(a5)
  la a5, y
  lw a5, 0(a5)
  addi a4, a5, 2
  la a5, y
  sw a4, 0(a5)
  la a5, z
  lw a5, 0(a5)
  addi a4, a5, 3
  la a5, z
  sw a4, 0(a5)
  la a5, a
  lw a5, 0(a5)
  addi a4, a5, 4
  la a5, a
  sw a4, 0(a5)
  la a5, b
  lw a5, 0(a5)
  addi a4, a5, 5
  la a5, b
  sw a4, 0(a5)
  la a5, c
  lw a5, 0(a5)
  addi a4, a5, 6
  la a5, c
  sw a4, 0(a5)
  la a5, d
  lw a5, 0(a5)
  addi a4, a5, 7
  la a5, d
  sw a4, 0(a5)
  la a5, e
  lw a5, 0(a5)
  addi a4, a5, 8
  la a5, e
  sw a4, 0(a5)
  la a5, f
  lw a5, 0(a5)
  addi a4, a5, 9
  la a5, f
  sw a4, 0(a5)
  la a5, g
  lw a5, 0(a5)
  addi a4, a5, 10
  la a5, g
  sw a4, 0(a5)
  la a5, h
  lw a5, 0(a5)
  addi a4, a5, 11
  la a5, h
  sw a4, 0(a5)
  la a5, i
  lw a5, 0(a5)
  addi a4, a5, 12
  la a5, i
  sw a4, 0(a5)
  la a5, j
  lw a5, 0(a5)
  addi a4, a5, 13
  la a5, j
  sw a4, 0(a5)
  la a5, k
  lw a5, 0(a5)
  addi a4, a5, 14
  la a5, k
  sw a4, 0(a5)
  la a5, l
  lw a5, 0(a5)
  addi a4, a5, 15
  la a5, l
  sw a4, 0(a5)
  la a5, m
  lw a5, 0(a5)
  addi a4, a5, 16
  la a5, m
  sw a4, 0(a5)
  la a5, n
  lw a5, 0(a5)
  addi a4, a5, 17
  la a5, n
  sw a4, 0(a5)
  la a5, o
  lw a5, 0(a5)
  addi a4, a5, 18
  la a5, o
  sw a4, 0(a5)
  la a5, p
  lw a5, 0(a5)
  addi a4, a5, 19
  la a5, p
  sw a4, 0(a5)
  la a5, q
  lw a5, 0(a5)
  addi a4, a5, 20
  la a5, q
  sw a4, 0(a5)
  lw a5, 76(sp)
  slli a5, a5, 1
  sw a5, 76(sp)
  lw a5, 72(sp)
  slli a5, a5, 1
  sw a5, 72(sp)
  lw a5, 68(sp)
  slli a5, a5, 1
  sw a5, 68(sp)
  lw a5, 64(sp)
  slli a5, a5, 1
  sw a5, 64(sp)
  lw a5, 60(sp)
  slli a5, a5, 1
  sw a5, 60(sp)
  lw a5, 56(sp)
  slli a5, a5, 1
  sw a5, 56(sp)
  lw a5, 52(sp)
  slli a5, a5, 1
  sw a5, 52(sp)
  lw a5, 48(sp)
  slli a5, a5, 1
  sw a5, 48(sp)
  lw a5, 44(sp)
  slli a5, a5, 1
  sw a5, 44(sp)
  lw a5, 40(sp)
  slli a5, a5, 1
  sw a5, 40(sp)
  lw a5, 36(sp)
  slli a5, a5, 1
  sw a5, 36(sp)
  lw a5, 32(sp)
  slli a5, a5, 1
  sw a5, 32(sp)
  lw a5, 28(sp)
  slli a5, a5, 1
  sw a5, 28(sp)
  lw a5, 24(sp)
  slli a5, a5, 1
  sw a5, 24(sp)
  lw a5, 20(sp)
  slli a5, a5, 1
  sw a5, 20(sp)
  lw a5, 16(sp)
  slli a5, a5, 1
  sw a5, 16(sp)
  lw a5, 12(sp)
  slli a5, a5, 1
  sw a5, 12(sp)
  lw a5, 8(sp)
  slli a5, a5, 1
  sw a5, 8(sp)
  lw a5, 4(sp)
  slli a5, a5, 1
  sw a5, 4(sp)
  lw a5, 0(sp)
  slli a5, a5, 1
  sw a5, 0(sp)
  lw a4, 76(sp)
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
  add a4, a4, a5
  lw a5, 4(sp)
  add a4, a4, a5
  lw a5, 0(sp)
  add a4, a4, a5
  la a5, x
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, y
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, z
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, a
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, b
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, c
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, d
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, e
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, f
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, g
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, h
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, i
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, j
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, k
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, l
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, m
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, n
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, o
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, p
  lw a5, 0(a5)
  add a4, a4, a5
  la a5, q
  lw a5, 0(a5)
  add a5, a4, a5
  mv a0, a5
  addi sp, sp, 80
  li a7, 93
  ecall