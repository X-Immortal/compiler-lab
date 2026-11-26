; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  br label %while.cond

while.cond: ; preds = %while.body, %entry
  br i1 false, label %while.body, label %while.end

while.body: ; preds = %while.cond
  br label %while.cond

while.end: ; preds = %while.cond
  %tobool = icmp ne i32 3, 0
  %lnot = xor i1 %tobool, true
  %lnot.ext = zext i1 %lnot to i32
  ret i32 %lnot.ext
}

