; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %tobool = icmp ne i32 0, 0
  br i1 %tobool, label %while.body, label %if.end

while.body: ; preds = %entry, %while.body
  br label %while.body

if.end: ; preds = %entry
  ret i32 10
}

