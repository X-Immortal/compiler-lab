; ModuleID = 'module'
source_filename = "module"

@g1 = global i32 2
@g2 = global i32 3

define i32 @main() {
entry:
  br label %while.cond

while.cond: ; preds = %while.body, %entry
  %b.0 = phi i32 [ 1, %entry ], [ %add, %while.body ]
  %a.0 = phi i32 [ 0, %entry ], [ %b.0, %while.body ]
  %i.0 = phi i32 [ 0, %entry ], [ %add1, %while.body ]
  %cmp = icmp slt i32 %i.0, 15
  br i1 %cmp, label %while.body, label %while.end

while.body: ; preds = %while.cond
  %add = add i32 %a.0, %b.0
  %add1 = add i32 %i.0, 1
  br label %while.cond

while.end: ; preds = %while.cond
  %add2 = add i32 %a.0, %b.0
  ret i32 %add2
}

