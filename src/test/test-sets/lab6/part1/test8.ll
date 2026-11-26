 ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %retval = alloca i32
  %a = alloca i32
  store i32 0, i32* %retval
  store i32 0, i32* %a
  br label %while.cond

while.cond: ; preds = %while.body, %entry
  br i1 false, label %while.body, label %while.end

while.body: ; preds = %while.cond
  br label %while.cond

while.end: ; preds = %while.cond
  store i32 3, i32* %a
  %0 = load i32, i32* %a
  %tobool = icmp ne i32 %0, 0
  %lnot = xor i1 %tobool, true
  %lnot.ext = zext i1 %lnot to i32
  ret i32 %lnot.ext
}

