; ModuleID = 'module'
source_filename = "module"

@gc1 = constant i32 2
@gc2 = constant i32 5
@gc3 = constant i32 7
@g1 = global i32 3
@g2 = global i32 11
@g3 = global i32 13
@g4 = global i32 17

define i32 @main() {
entry:
  %retval = alloca i32
  %a1 = alloca i32
  %a2 = alloca i32
  %a3 = alloca i32
  %a4 = alloca i32
  %a5 = alloca i32
  %a6 = alloca i32
  %a7 = alloca i32
  %a8 = alloca i32
  %b1 = alloca i32
  %b2 = alloca i32
  %b3 = alloca i32
  %b4 = alloca i32
  %b5 = alloca i32
  %b6 = alloca i32
  %b7 = alloca i32
  %b8 = alloca i32
  %b9 = alloca i32
  %b10 = alloca i32
  %c1 = alloca i32
  %c2 = alloca i32
  %c3 = alloca i32
  %c4 = alloca i32
  %c5 = alloca i32
  %c6 = alloca i32
  %c7 = alloca i32
  %c8 = alloca i32
  %c9 = alloca i32
  %c10 = alloca i32
  %d1 = alloca i32
  %d2 = alloca i32
  %d3 = alloca i32
  %d4 = alloca i32
  %d5 = alloca i32
  %d6 = alloca i32
  store i32 0, i32* %retval
  %0 = load i32, i32* @g1
  %add = add i32 6, %0
  store i32 %add, i32* %a1
  %1 = load i32, i32* @g2
  %rem = srem i32 %1, 6
  %mul = mul i32 %rem, 5
  store i32 %mul, i32* %a2
  %2 = load i32, i32* %a1
  %mul1 = mul i32 %2, 8
  store i32 %mul1, i32* %a3
  %3 = load i32, i32* %a2
  %4 = load i32, i32* @g3
  %add2 = add i32 %3, %4
  %div = sdiv i32 %add2, 4
  store i32 %div, i32* %a4
  %5 = load i32, i32* %a3
  %6 = load i32, i32* @g4
  %sub = sub i32 %5, %6
  store i32 %sub, i32* %a5
  %7 = load i32, i32* %a5
  %rem3 = srem i32 %7, 128
  %8 = load i32, i32* %a1
  %add4 = add i32 %rem3, %8
  store i32 %add4, i32* %a6
  %9 = load i32, i32* %a6
  %div5 = sdiv i32 %9, 8
  %sub6 = sub i32 15, %div5
  store i32 %sub6, i32* %a7
  %10 = load i32, i32* %a7
  %sub7 = sub i32 0, %10
  %11 = load i32, i32* @g1
  %add8 = add i32 %11, 2
  %mul9 = mul i32 %sub7, %add8
  store i32 %mul9, i32* %a8
  %12 = load i32, i32* %a8
  %13 = load i32, i32* @g2
  %mul10 = mul i32 %13, 2
  %add11 = add i32 %12, %mul10
  store i32 %add11, i32* %b1
  %14 = load i32, i32* %b1
  %rem12 = srem i32 %14, 20
  %mul13 = mul i32 %rem12, 3
  store i32 %mul13, i32* %b2
  %15 = load i32, i32* %b2
  %mul14 = mul i32 %15, 4
  %add15 = add i32 %mul14, 3
  store i32 %add15, i32* %b3
  %16 = load i32, i32* @g3
  %mul16 = mul i32 %16, 5
  %17 = load i32, i32* %b3
  %div17 = sdiv i32 %17, 7
  %sub18 = sub i32 %mul16, %div17
  %18 = load i32, i32* %a5
  %rem19 = srem i32 %18, 10
  %mul20 = mul i32 %rem19, 2
  %add21 = add i32 %sub18, %mul20
  store i32 %add21, i32* %b4
  %19 = load i32, i32* %b4
  %mul22 = mul i32 %19, 2
  store i32 %mul22, i32* %b5
  %20 = load i32, i32* %b5
  %mul23 = mul i32 %20, 2
  %add24 = add i32 %mul23, 31
  store i32 %add24, i32* %b6
  %21 = load i32, i32* %b6
  %rem25 = srem i32 %21, 50
  %add26 = add i32 %rem25, 7
  %rem27 = srem i32 %add26, 32
  %mul28 = mul i32 %rem27, 3
  store i32 %mul28, i32* %b7
  %22 = load i32, i32* %b7
  %mul29 = mul i32 %22, 8
  %sub30 = sub i32 %mul29, 17
  store i32 %sub30, i32* %b8
  %23 = load i32, i32* %b8
  %div31 = sdiv i32 %23, 10
  %24 = load i32, i32* %a2
  %rem32 = srem i32 %24, 7
  %add33 = add i32 %div31, %rem32
  store i32 %add33, i32* %b9
  %25 = load i32, i32* %b9
  %mul34 = mul i32 %25, 4
  %rem35 = srem i32 %mul34, 97
  store i32 %rem35, i32* %b10
  %26 = load i32, i32* %b10
  %mul36 = mul i32 %26, 7
  %27 = load i32, i32* @g4
  %rem37 = srem i32 %27, 6
  %mul38 = mul i32 %rem37, 5
  %add39 = add i32 %mul36, %mul38
  store i32 %add39, i32* %c1
  %28 = load i32, i32* %c1
  %rem40 = srem i32 %28, 256
  %add41 = add i32 %rem40, 1
  store i32 %add41, i32* %c2
  %29 = load i32, i32* %c2
  %mul42 = mul i32 %29, 2
  %add43 = add i32 %mul42, 1
  %div44 = sdiv i32 %add43, 3
  store i32 %div44, i32* %c3
  %30 = load i32, i32* %c3
  %rem45 = srem i32 %30, 50
  %mul46 = mul i32 %rem45, 3
  %31 = load i32, i32* @g1
  %mul47 = mul i32 %31, 16
  %add48 = add i32 %mul46, %mul47
  store i32 %add48, i32* %c4
  %32 = load i32, i32* %c4
  %33 = load i32, i32* %a8
  %add49 = add i32 %32, %33
  store i32 %add49, i32* %c5
  %34 = load i32, i32* %c5
  %mul50 = mul i32 %34, 8
  %sub51 = sub i32 %mul50, 255
  store i32 %sub51, i32* %c6
  %35 = load i32, i32* %c6
  %rem52 = srem i32 %35, 100
  %mul53 = mul i32 %rem52, 5
  %add54 = add i32 %mul53, 26
  store i32 %add54, i32* %c7
  %36 = load i32, i32* %c7
  %mul55 = mul i32 %36, 5
  store i32 %mul55, i32* %c8
  %37 = load i32, i32* %c8
  %38 = load i32, i32* @g2
  %mul56 = mul i32 %38, 2
  %sub57 = sub i32 %37, %mul56
  store i32 %sub57, i32* %c9
  %39 = load i32, i32* %c9
  %div58 = sdiv i32 %39, 4
  store i32 %div58, i32* %c10
  %40 = load i32, i32* %a1
  %41 = load i32, i32* %b1
  %add59 = add i32 %40, %41
  %42 = load i32, i32* %c1
  %add60 = add i32 %add59, %42
  %rem61 = srem i32 %add60, 97
  store i32 %rem61, i32* %d1
  %43 = load i32, i32* %d1
  %mul62 = mul i32 %43, 4
  %rem63 = srem i32 %mul62, 13
  %add64 = add i32 34, %rem63
  store i32 %add64, i32* %d2
  %44 = load i32, i32* %c10
  %rem65 = srem i32 %44, 50
  %mul66 = mul i32 %rem65, 3
  store i32 %mul66, i32* %d3
  %45 = load i32, i32* %d2
  %mul67 = mul i32 %45, 7
  %46 = load i32, i32* %d3
  %add68 = add i32 %mul67, %46
  store i32 %add68, i32* %d4
  %47 = load i32, i32* %d4
  %add69 = add i32 %47, 256
  store i32 %add69, i32* %d4
  %48 = load i32, i32* %d4
  %mul70 = mul i32 %48, 2
  %add71 = add i32 %mul70, 3
  store i32 %add71, i32* %d5
  %49 = load i32, i32* %d5
  %rem72 = srem i32 %49, 1000
  %mul73 = mul i32 %rem72, 2
  store i32 %mul73, i32* %d6
  %50 = load i32, i32* @g1
  %add74 = add i32 14, %50
  %51 = load i32, i32* @g2
  %add75 = add i32 %add74, %51
  %52 = load i32, i32* @g3
  %add76 = add i32 %add75, %52
  %53 = load i32, i32* @g4
  %add77 = add i32 %add76, %53
  %54 = load i32, i32* %a1
  %add78 = add i32 %add77, %54
  %55 = load i32, i32* %a2
  %add79 = add i32 %add78, %55
  %56 = load i32, i32* %a3
  %add80 = add i32 %add79, %56
  %57 = load i32, i32* %a4
  %add81 = add i32 %add80, %57
  %58 = load i32, i32* %a5
  %add82 = add i32 %add81, %58
  %59 = load i32, i32* %a6
  %add83 = add i32 %add82, %59
  %60 = load i32, i32* %a7
  %add84 = add i32 %add83, %60
  %61 = load i32, i32* %a8
  %add85 = add i32 %add84, %61
  %62 = load i32, i32* %b1
  %add86 = add i32 %add85, %62
  %63 = load i32, i32* %b2
  %add87 = add i32 %add86, %63
  %64 = load i32, i32* %b3
  %add88 = add i32 %add87, %64
  %65 = load i32, i32* %b4
  %add89 = add i32 %add88, %65
  %66 = load i32, i32* %b5
  %add90 = add i32 %add89, %66
  %67 = load i32, i32* %b6
  %add91 = add i32 %add90, %67
  %68 = load i32, i32* %b7
  %add92 = add i32 %add91, %68
  %69 = load i32, i32* %b8
  %add93 = add i32 %add92, %69
  %70 = load i32, i32* %b9
  %add94 = add i32 %add93, %70
  %71 = load i32, i32* %b10
  %add95 = add i32 %add94, %71
  %72 = load i32, i32* %c1
  %add96 = add i32 %add95, %72
  %73 = load i32, i32* %c2
  %add97 = add i32 %add96, %73
  %74 = load i32, i32* %c3
  %add98 = add i32 %add97, %74
  %75 = load i32, i32* %c4
  %add99 = add i32 %add98, %75
  %76 = load i32, i32* %c5
  %add100 = add i32 %add99, %76
  %77 = load i32, i32* %c6
  %add101 = add i32 %add100, %77
  %78 = load i32, i32* %c7
  %add102 = add i32 %add101, %78
  %79 = load i32, i32* %c8
  %add103 = add i32 %add102, %79
  %80 = load i32, i32* %c9
  %add104 = add i32 %add103, %80
  %81 = load i32, i32* %c10
  %add105 = add i32 %add104, %81
  %82 = load i32, i32* %d1
  %add106 = add i32 %add105, %82
  %83 = load i32, i32* %d2
  %add107 = add i32 %add106, %83
  %84 = load i32, i32* %d3
  %add108 = add i32 %add107, %84
  %85 = load i32, i32* %d4
  %add109 = add i32 %add108, %85
  %86 = load i32, i32* %d5
  %add110 = add i32 %add109, %86
  %87 = load i32, i32* %d6
  %add111 = add i32 %add110, %87
  ret i32 %add111
}

