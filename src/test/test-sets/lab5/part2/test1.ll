; ModuleID = 'module'
source_filename = "module"

@g1 = constant i32 3
@g2 = constant i32 7
@g3 = constant i32 11

define i32 @main() {
entry:
  %retval = alloca i32
  %a = alloca i32
  %b = alloca i32
  %c = alloca i32
  %d = alloca i32
  store i32 0, i32* %retval
  store i32 6, i32* %a
  %0 = load i32, i32* %a
  %add = add i32 %0, 3
  store i32 %add, i32* %a
  %1 = load i32, i32* %a
  %mul = mul i32 %1, 3
  store i32 %mul, i32* %a
  %2 = load i32, i32* %a
  %div = sdiv i32 %2, 3
  %add1 = add i32 %div, 7
  store i32 %add1, i32* %b
  %3 = load i32, i32* %b
  %mul2 = mul i32 %3, 4
  store i32 %mul2, i32* %c
  %4 = load i32, i32* %c
  %sub = sub i32 %4, 18
  store i32 %sub, i32* %c
  %5 = load i32, i32* %c
  %rem = srem i32 %5, 6
  %mul3 = mul i32 8, %rem
  store i32 %mul3, i32* %d
  %6 = load i32, i32* %d
  %7 = load i32, i32* %b
  %rem4 = srem i32 %7, 22
  %mul5 = mul i32 %rem4, 2
  %add6 = add i32 %6, %mul5
  store i32 %add6, i32* %d
  %8 = load i32, i32* %d
  %div7 = sdiv i32 %8, 4
  store i32 %div7, i32* %d
  %9 = load i32, i32* %a
  %10 = load i32, i32* %d
  %rem8 = srem i32 %10, 3
  %mul9 = mul i32 %rem8, 2
  %mul10 = mul i32 %9, %mul9
  %11 = load i32, i32* %c
  %mul11 = mul i32 %mul10, %11
  %12 = load i32, i32* %b
  %add12 = add i32 %12, 35
  %sub13 = sub i32 %mul11, %add12
  ret i32 %sub13
}

