; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %tobool = icmp ne i32 0, 0
  br i1 %tobool, label %if.then, label %if.else

if.then: ; preds = %entry
  br label %while.body

while.body: ; preds = %while.body, %if.then
  br label %while.body

if.else: ; preds = %entry
  br label %if.end

if.end: ; preds = %if.else
  ret i32 10
}

