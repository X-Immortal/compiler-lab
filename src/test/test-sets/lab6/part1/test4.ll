; ModuleID = 'module'
source_filename = "module"

@INT_MAX = constant i32 2147483647
@INT_MIN = constant i32 -2147483648

define i32 @main() {
entry:
  %retval = alloca i32
  %a = alloca i32
  %b = alloca i32
  %c = alloca i32
  %counter = alloca i32
  %result = alloca i32
  store i32 0, i32* %retval
  store i32 2147483647, i32* %a
  store i32 1, i32* %b
  store i32 -1, i32* %c
  store i32 0, i32* %counter
  store i32 0, i32* %result
  br label %while.cond

while.cond: ; preds = %if.end40, %entry
  %0 = load i32, i32* %counter
  %cmp = icmp slt i32 %0, 5
  br i1 %cmp, label %while.body, label %while.end

while.body: ; preds = %while.cond
  %1 = load i32, i32* %a
  %2 = load i32, i32* %b
  %add = add i32 %1, %2
  %cmp1 = icmp sgt i32 %add, 2147483647
  br i1 %cmp1, label %if.then, label %if.end

if.then: ; preds = %while.body
  %3 = load i32, i32* %result
  %sub = sub i32 %3, 10
  store i32 %sub, i32* %result
  %4 = load i32, i32* %c
  %add2 = add i32 %4, 1
  store i32 %add2, i32* %c
  br label %if.end

if.end: ; preds = %if.then, %while.body
  %5 = load i32, i32* %a
  %mul = mul i32 %5, 2
  %cmp3 = icmp sle i32 %mul, -2147483648
  br i1 %cmp3, label %if.then4, label %if.end5

if.then4: ; preds = %if.end
  %6 = load i32, i32* %result
  %div = sdiv i32 %6, 2
  store i32 %div, i32* %result
  br label %if.end5

if.end5: ; preds = %if.then4, %if.end
  %7 = load i32, i32* %c
  %cmp6 = icmp ne i32 %7, 0
  br i1 %cmp6, label %if.then7, label %if.end17

if.then7: ; preds = %if.end5
  %8 = load i32, i32* %result
  %9 = load i32, i32* %c
  %rem = srem i32 %8, %9
  %cmp8 = icmp eq i32 %rem, 0
  br i1 %cmp8, label %if.then9, label %if.else

if.then9: ; preds = %if.then7
  %10 = load i32, i32* %result
  %add10 = add i32 %10, 1
  store i32 %add10, i32* %result
  br label %if.end16

if.else: ; preds = %if.then7
  %11 = load i32, i32* %result
  %12 = load i32, i32* %c
  %div11 = sdiv i32 %11, %12
  %cmp12 = icmp slt i32 %div11, -5
  br i1 %cmp12, label %if.then13, label %if.end15

if.then13: ; preds = %if.else
  %13 = load i32, i32* %result
  %mul14 = mul i32 %13, 2
  store i32 %mul14, i32* %result
  br label %if.end15

if.end15: ; preds = %if.then13, %if.else
  br label %if.end16

if.end16: ; preds = %if.end15, %if.then9
  br label %if.end17

if.end17: ; preds = %if.end16, %if.end5
  %14 = load i32, i32* %b
  %15 = load i32, i32* %result
  %cmp19 = icmp eq i32 0, %15
  br i1 %cmp19, label %if.then20, label %if.end22

if.then20: ; preds = %if.end17
  %16 = load i32, i32* %result
  %add21 = add i32 %16, 1
  store i32 %add21, i32* %result
  br label %if.end22

if.end22: ; preds = %if.then20, %if.end17
  %17 = load i32, i32* %a
  %18 = load i32, i32* %b
  %sub23 = sub i32 %17, %18
  %cmp24 = icmp sge i32 %sub23, 2147483647
  br i1 %cmp24, label %if.then25, label %if.else27

if.then25: ; preds = %if.end22
  %19 = load i32, i32* %result
  %sub26 = sub i32 %19, 100
  store i32 %sub26, i32* %result
  store i32 -1073741824, i32* %a
  br label %if.end33

if.else27: ; preds = %if.end22
  %20 = load i32, i32* %c
  %mul28 = mul i32 %20, 3
  %cmp29 = icmp sle i32 %mul28, -2147483643
  br i1 %cmp29, label %if.then30, label %if.end32

if.then30: ; preds = %if.else27
  %21 = load i32, i32* %result
  %add31 = add i32 %21, 5
  store i32 %add31, i32* %result
  br label %if.end32

if.end32: ; preds = %if.then30, %if.else27
  br label %if.end33

if.end33: ; preds = %if.end32, %if.then25
  %22 = load i32, i32* %counter
  %mul34 = mul i32 %22, 4
  %cmp35 = icmp sgt i32 %mul34, 7
  br i1 %cmp35, label %if.then36, label %if.else38

if.then36: ; preds = %if.end33
  %23 = load i32, i32* %b
  %sub37 = sub i32 %23, 2
  store i32 %sub37, i32* %b
  br label %if.end40

if.else38: ; preds = %if.end33
  %24 = load i32, i32* %c
  %add39 = add i32 %24, 3
  store i32 %add39, i32* %c
  br label %if.end40

if.end40: ; preds = %if.else38, %if.then36
  %25 = load i32, i32* %counter
  %add41 = add i32 %25, 1
  store i32 %add41, i32* %counter
  br label %while.cond

while.end: ; preds = %while.cond
  %26 = load i32, i32* %result
  %add42 = add i32 %26, 2147483647
  %cmp43 = icmp eq i32 %add42, 0
  br i1 %cmp43, label %if.then44, label %if.else47

if.then44: ; preds = %while.end
  %27 = load i32, i32* %result
  %rem45 = srem i32 %27, 7
  %add46 = add i32 %rem45, 1
  store i32 %add46, i32* %retval
  br label %return

if.else47: ; preds = %while.end
  %28 = load i32, i32* %result
  %cmp48 = icmp slt i32 -2147483648, %28
  br i1 %cmp48, label %if.then49, label %if.else52

if.then49: ; preds = %if.else47
  %29 = load i32, i32* %result
  %sub50 = sub i32 %29, -2147483648
  %mul51 = mul i32 %sub50, 2
  store i32 %mul51, i32* %retval
  br label %return

if.else52: ; preds = %if.else47
  %30 = load i32, i32* %result
  %add53 = add i32 1073741823, %30
  store i32 %add53, i32* %retval
  br label %return

return: ; preds = %if.else52, %if.then49, %if.then44
  %31 = load i32, i32* %retval
  ret i32 %31
}

