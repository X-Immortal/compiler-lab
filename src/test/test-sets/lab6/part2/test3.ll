; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %add = add i32 5, 5
  br label %while.cond

while.cond: ; preds = %while.body, %entry
  %counter.0 = phi i32 [ 0, %entry ], [ %add2, %while.body ]
  %temp.0 = phi i32 [ 5, %entry ], [ %add1, %while.body ]
  %cmp = icmp slt i32 %counter.0, 3
  br i1 %cmp, label %while.body, label %while.end

while.body: ; preds = %while.cond
  %add1 = add i32 %temp.0, 10
  %add2 = add i32 %counter.0, 1
  br label %while.cond

while.end: ; preds = %while.cond
  %add3 = add i32 %add, %temp.0
  %add4 = add i32 %add3, 3
  ret i32 %add4
}

