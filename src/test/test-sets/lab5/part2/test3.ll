; ModuleID = 'module'
source_filename = "module"

@x = global i32 1
@y = global i32 2
@z = global i32 3
@a = global i32 4
@b = global i32 5
@c = global i32 6
@d = global i32 7
@e = global i32 8
@f = global i32 9
@g = global i32 10
@h = global i32 11
@i = global i32 12
@j = global i32 13
@k = global i32 14
@l = global i32 15
@m = global i32 16
@n = global i32 17
@o = global i32 18
@p = global i32 19
@q = global i32 20

define i32 @main() {
entry:
  %retval = alloca i32
  %x1 = alloca i32
  %x2 = alloca i32
  %x3 = alloca i32
  %x4 = alloca i32
  %x5 = alloca i32
  %x6 = alloca i32
  %x7 = alloca i32
  %x8 = alloca i32
  %x9 = alloca i32
  %x10 = alloca i32
  %x11 = alloca i32
  %x12 = alloca i32
  %x13 = alloca i32
  %x14 = alloca i32
  %x15 = alloca i32
  %x16 = alloca i32
  %x17 = alloca i32
  %x18 = alloca i32
  %x19 = alloca i32
  %x20 = alloca i32
  store i32 0, i32* %retval
  store i32 1, i32* %x1
  store i32 2, i32* %x2
  store i32 3, i32* %x3
  store i32 4, i32* %x4
  store i32 5, i32* %x5
  store i32 6, i32* %x6
  store i32 7, i32* %x7
  store i32 8, i32* %x8
  store i32 9, i32* %x9
  store i32 10, i32* %x10
  store i32 11, i32* %x11
  store i32 12, i32* %x12
  store i32 13, i32* %x13
  store i32 14, i32* %x14
  store i32 15, i32* %x15
  store i32 16, i32* %x16
  store i32 17, i32* %x17
  store i32 18, i32* %x18
  store i32 19, i32* %x19
  store i32 20, i32* %x20
  %0 = load i32, i32* @x
  %add = add i32 %0, 1
  store i32 %add, i32* @x
  %1 = load i32, i32* @y
  %add1 = add i32 %1, 2
  store i32 %add1, i32* @y
  %2 = load i32, i32* @z
  %add2 = add i32 %2, 3
  store i32 %add2, i32* @z
  %3 = load i32, i32* @a
  %add3 = add i32 %3, 4
  store i32 %add3, i32* @a
  %4 = load i32, i32* @b
  %add4 = add i32 %4, 5
  store i32 %add4, i32* @b
  %5 = load i32, i32* @c
  %add5 = add i32 %5, 6
  store i32 %add5, i32* @c
  %6 = load i32, i32* @d
  %add6 = add i32 %6, 7
  store i32 %add6, i32* @d
  %7 = load i32, i32* @e
  %add7 = add i32 %7, 8
  store i32 %add7, i32* @e
  %8 = load i32, i32* @f
  %add8 = add i32 %8, 9
  store i32 %add8, i32* @f
  %9 = load i32, i32* @g
  %add9 = add i32 %9, 10
  store i32 %add9, i32* @g
  %10 = load i32, i32* @h
  %add10 = add i32 %10, 11
  store i32 %add10, i32* @h
  %11 = load i32, i32* @i
  %add11 = add i32 %11, 12
  store i32 %add11, i32* @i
  %12 = load i32, i32* @j
  %add12 = add i32 %12, 13
  store i32 %add12, i32* @j
  %13 = load i32, i32* @k
  %add13 = add i32 %13, 14
  store i32 %add13, i32* @k
  %14 = load i32, i32* @l
  %add14 = add i32 %14, 15
  store i32 %add14, i32* @l
  %15 = load i32, i32* @m
  %add15 = add i32 %15, 16
  store i32 %add15, i32* @m
  %16 = load i32, i32* @n
  %add16 = add i32 %16, 17
  store i32 %add16, i32* @n
  %17 = load i32, i32* @o
  %add17 = add i32 %17, 18
  store i32 %add17, i32* @o
  %18 = load i32, i32* @p
  %add18 = add i32 %18, 19
  store i32 %add18, i32* @p
  %19 = load i32, i32* @q
  %add19 = add i32 %19, 20
  store i32 %add19, i32* @q
  %20 = load i32, i32* %x1
  %mul = mul i32 %20, 2
  store i32 %mul, i32* %x1
  %21 = load i32, i32* %x2
  %mul20 = mul i32 %21, 2
  store i32 %mul20, i32* %x2
  %22 = load i32, i32* %x3
  %mul21 = mul i32 %22, 2
  store i32 %mul21, i32* %x3
  %23 = load i32, i32* %x4
  %mul22 = mul i32 %23, 2
  store i32 %mul22, i32* %x4
  %24 = load i32, i32* %x5
  %mul23 = mul i32 %24, 2
  store i32 %mul23, i32* %x5
  %25 = load i32, i32* %x6
  %mul24 = mul i32 %25, 2
  store i32 %mul24, i32* %x6
  %26 = load i32, i32* %x7
  %mul25 = mul i32 %26, 2
  store i32 %mul25, i32* %x7
  %27 = load i32, i32* %x8
  %mul26 = mul i32 %27, 2
  store i32 %mul26, i32* %x8
  %28 = load i32, i32* %x9
  %mul27 = mul i32 %28, 2
  store i32 %mul27, i32* %x9
  %29 = load i32, i32* %x10
  %mul28 = mul i32 %29, 2
  store i32 %mul28, i32* %x10
  %30 = load i32, i32* %x11
  %mul29 = mul i32 %30, 2
  store i32 %mul29, i32* %x11
  %31 = load i32, i32* %x12
  %mul30 = mul i32 %31, 2
  store i32 %mul30, i32* %x12
  %32 = load i32, i32* %x13
  %mul31 = mul i32 %32, 2
  store i32 %mul31, i32* %x13
  %33 = load i32, i32* %x14
  %mul32 = mul i32 %33, 2
  store i32 %mul32, i32* %x14
  %34 = load i32, i32* %x15
  %mul33 = mul i32 %34, 2
  store i32 %mul33, i32* %x15
  %35 = load i32, i32* %x16
  %mul34 = mul i32 %35, 2
  store i32 %mul34, i32* %x16
  %36 = load i32, i32* %x17
  %mul35 = mul i32 %36, 2
  store i32 %mul35, i32* %x17
  %37 = load i32, i32* %x18
  %mul36 = mul i32 %37, 2
  store i32 %mul36, i32* %x18
  %38 = load i32, i32* %x19
  %mul37 = mul i32 %38, 2
  store i32 %mul37, i32* %x19
  %39 = load i32, i32* %x20
  %mul38 = mul i32 %39, 2
  store i32 %mul38, i32* %x20
  %40 = load i32, i32* %x1
  %41 = load i32, i32* %x2
  %add39 = add i32 %40, %41
  %42 = load i32, i32* %x3
  %add40 = add i32 %add39, %42
  %43 = load i32, i32* %x4
  %add41 = add i32 %add40, %43
  %44 = load i32, i32* %x5
  %add42 = add i32 %add41, %44
  %45 = load i32, i32* %x6
  %add43 = add i32 %add42, %45
  %46 = load i32, i32* %x7
  %add44 = add i32 %add43, %46
  %47 = load i32, i32* %x8
  %add45 = add i32 %add44, %47
  %48 = load i32, i32* %x9
  %add46 = add i32 %add45, %48
  %49 = load i32, i32* %x10
  %add47 = add i32 %add46, %49
  %50 = load i32, i32* %x11
  %add48 = add i32 %add47, %50
  %51 = load i32, i32* %x12
  %add49 = add i32 %add48, %51
  %52 = load i32, i32* %x13
  %add50 = add i32 %add49, %52
  %53 = load i32, i32* %x14
  %add51 = add i32 %add50, %53
  %54 = load i32, i32* %x15
  %add52 = add i32 %add51, %54
  %55 = load i32, i32* %x16
  %add53 = add i32 %add52, %55
  %56 = load i32, i32* %x17
  %add54 = add i32 %add53, %56
  %57 = load i32, i32* %x18
  %add55 = add i32 %add54, %57
  %58 = load i32, i32* %x19
  %add56 = add i32 %add55, %58
  %59 = load i32, i32* %x20
  %add57 = add i32 %add56, %59
  %60 = load i32, i32* @x
  %add58 = add i32 %add57, %60
  %61 = load i32, i32* @y
  %add59 = add i32 %add58, %61
  %62 = load i32, i32* @z
  %add60 = add i32 %add59, %62
  %63 = load i32, i32* @a
  %add61 = add i32 %add60, %63
  %64 = load i32, i32* @b
  %add62 = add i32 %add61, %64
  %65 = load i32, i32* @c
  %add63 = add i32 %add62, %65
  %66 = load i32, i32* @d
  %add64 = add i32 %add63, %66
  %67 = load i32, i32* @e
  %add65 = add i32 %add64, %67
  %68 = load i32, i32* @f
  %add66 = add i32 %add65, %68
  %69 = load i32, i32* @g
  %add67 = add i32 %add66, %69
  %70 = load i32, i32* @h
  %add68 = add i32 %add67, %70
  %71 = load i32, i32* @i
  %add69 = add i32 %add68, %71
  %72 = load i32, i32* @j
  %add70 = add i32 %add69, %72
  %73 = load i32, i32* @k
  %add71 = add i32 %add70, %73
  %74 = load i32, i32* @l
  %add72 = add i32 %add71, %74
  %75 = load i32, i32* @m
  %add73 = add i32 %add72, %75
  %76 = load i32, i32* @n
  %add74 = add i32 %add73, %76
  %77 = load i32, i32* @o
  %add75 = add i32 %add74, %77
  %78 = load i32, i32* @p
  %add76 = add i32 %add75, %78
  %79 = load i32, i32* @q
  %add77 = add i32 %add76, %79
  ret i32 %add77
}

