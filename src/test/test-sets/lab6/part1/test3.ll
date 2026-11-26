; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %retval = alloca i32
  %FLAG_A = alloca i32
  %FLAG_B = alloca i32
  %FLAG_C = alloca i32
  %LOOP_COUNT = alloca i32
  %result = alloca i32
  %counter = alloca i32
  %temp = alloca i32
  %unused_var = alloca i32
  store i32 0, i32* %retval
  store i32 0, i32* %FLAG_A
  store i32 5, i32* %FLAG_B
  store i32 10, i32* %FLAG_C
  store i32 3, i32* %LOOP_COUNT
  store i32 5, i32* %result
  store i32 0, i32* %counter
  store i32 0, i32* %temp
  %0 = load i32, i32* %result
  %add = add i32 %0, 5
  store i32 %add, i32* %result
  store i32 5, i32* %temp
  br label %while.cond

while.cond: ; preds = %while.body, %entry
  %1 = load i32, i32* %counter
  %cmp = icmp slt i32 %1, 3
  br i1 %cmp, label %while.body, label %while.end

while.body: ; preds = %while.cond
  %2 = load i32, i32* %temp
  %add1 = add i32 %2, 10
  store i32 %add1, i32* %temp
  %3 = load i32, i32* %counter
  %add2 = add i32 %3, 1
  store i32 %add2, i32* %counter
  br label %while.cond

while.end: ; preds = %while.cond
  store i32 10, i32* %unused_var
  %4 = load i32, i32* %result
  %5 = load i32, i32* %temp
  %add3 = add i32 %4, %5
  %add4 = add i32 %add3, 3
  ret i32 %add4
}

