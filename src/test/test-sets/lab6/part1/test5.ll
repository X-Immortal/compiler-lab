; ModuleID = 'module'
source_filename = "module"

@g1 = global i32 2
@g2 = global i32 3

define i32 @main() {
entry:
  %retval = alloca i32
  %i = alloca i32
  %a = alloca i32
  %b = alloca i32
  %t = alloca i32
  %t1 = alloca i32
  %t2 = alloca i32
  %t3 = alloca i32
  %t4 = alloca i32
  store i32 0, i32* %retval
  store i32 0, i32* %i
  store i32 0, i32* %a
  store i32 1, i32* %b
  store i32 0, i32* %t
  store i32 0, i32* %t1
  store i32 1, i32* %t2
  store i32 0, i32* %t3
  store i32 27, i32* %t4
  br label %while.cond

while.cond: ; preds = %while.body, %entry
  %0 = load i32, i32* %i
  %cmp = icmp slt i32 %0, 15
  br i1 %cmp, label %while.body, label %while.end

while.body: ; preds = %while.cond
  %1 = load i32, i32* %a
  %2 = load i32, i32* %b
  %add = add i32 %1, %2
  store i32 %add, i32* %t
  %3 = load i32, i32* %b
  store i32 %3, i32* %a
  %4 = load i32, i32* %t
  store i32 %4, i32* %b
  %5 = load i32, i32* %i
  %add1 = add i32 %5, 1
  store i32 %add1, i32* %i
  br label %while.cond

while.end: ; preds = %while.cond
  %6 = load i32, i32* %a
  %7 = load i32, i32* %b
  %add2 = add i32 %6, %7
  ret i32 %add2
}

