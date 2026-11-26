; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %retval = alloca i32
  %i = alloca i32
  store i32 0, i32* %retval
  store i32 0, i32* %i
  %0 = load i32, i32* %i
  %tobool = icmp ne i32 %0, 0
  br i1 %tobool, label %if.then, label %if.else

if.then: ; preds = %entry
  br label %while.body

while.body: ; preds = %while.body, %if.then
  br label %while.body

if.else: ; preds = %entry
  store i32 10, i32* %i
  br label %if.end

if.end: ; preds = %if.else
  %1 = load i32, i32* %i
  ret i32 %1
}

