; ModuleID = 'module'
source_filename = "module"

@INT_MAX = constant i32 2147483647
@INT_MIN = constant i32 -2147483648

define i32 @main() {
entry:
  br label %while.cond

while.cond: ; preds = %if.end33, %entry
  %result.0 = phi i32 [ 0, %entry ], [ %result.8, %if.end33 ]
  %counter.0 = phi i32 [ 0, %entry ], [ %add41, %if.end33 ]
  %c.0 = phi i32 [ -1, %entry ], [ %c.2, %if.end33 ]
  %b.0 = phi i32 [ 1, %entry ], [ %b.1, %if.end33 ]
  %a.0 = phi i32 [ 2147483647, %entry ], [ %a.1, %if.end33 ]
  %cmp = icmp slt i32 %counter.0, 5
  br i1 %cmp, label %while.body, label %while.end

while.body: ; preds = %while.cond
  %add = add i32 %a.0, %b.0
  %cmp1 = icmp sgt i32 %add, 2147483647
  %sub = sub i32 %result.0, 10
  %add2 = add i32 %c.0, 1
  %result.1 = select i1 %cmp1, i32 %sub, i32 %result.0
  %c.1 = select i1 %cmp1, i32 %add2, i32 %c.0
  %mul = mul i32 %a.0, 2
  %cmp3 = icmp sle i32 %mul, -2147483648
  %div = sdiv i32 %result.1, 2
  %result.2 = select i1 %cmp3, i32 %div, i32 %result.1
  %cmp6 = icmp ne i32 %c.1, 0
  br i1 %cmp6, label %if.then7, label %if.end17

if.then7: ; preds = %while.body
  %rem = srem i32 %result.2, %c.1
  %cmp8 = icmp eq i32 %rem, 0
  br i1 %cmp8, label %if.then9, label %if.else

if.then9: ; preds = %if.then7
  %add10 = add i32 %result.2, 1
  br label %if.end17

if.else: ; preds = %if.then7
  %div11 = sdiv i32 %result.2, %c.1
  %cmp12 = icmp slt i32 %div11, -5
  %mul14 = mul i32 %result.2, 2
  %spec.select = select i1 %cmp12, i32 %mul14, i32 %result.2
  br label %if.end17

if.end17: ; preds = %if.then9, %if.else, %while.body
  %result.5 = phi i32 [ %result.2, %while.body ], [ %add10, %if.then9 ], [ %spec.select, %if.else ]
  %cmp19 = icmp eq i32 0, %result.5
  %add21 = add i32 %result.5, 1
  %spec.select1 = select i1 %cmp19, i32 %add21, i32 %result.5
  %sub23 = sub i32 %a.0, %b.0
  %cmp24 = icmp sge i32 %sub23, 2147483647
  br i1 %cmp24, label %if.then25, label %if.else27

if.then25: ; preds = %if.end17
  %sub26 = sub i32 %spec.select1, 100
  br label %if.end33

if.else27: ; preds = %if.end17
  %mul28 = mul i32 %c.1, 3
  %cmp29 = icmp sle i32 %mul28, -2147483643
  %add31 = add i32 %spec.select1, 5
  %spec.select2 = select i1 %cmp29, i32 %add31, i32 %spec.select1
  br label %if.end33

if.end33: ; preds = %if.else27, %if.then25
  %result.8 = phi i32 [ %sub26, %if.then25 ], [ %spec.select2, %if.else27 ]
  %a.1 = phi i32 [ -1073741824, %if.then25 ], [ %a.0, %if.else27 ]
  %mul34 = mul i32 %counter.0, 4
  %cmp35 = icmp sgt i32 %mul34, 7
  %sub37 = sub i32 %b.0, 2
  %add39 = add i32 %c.1, 3
  %c.2 = select i1 %cmp35, i32 %c.1, i32 %add39
  %b.1 = select i1 %cmp35, i32 %sub37, i32 %b.0
  %add41 = add i32 %counter.0, 1
  br label %while.cond

while.end: ; preds = %while.cond
  %add42 = add i32 %result.0, 2147483647
  %cmp43 = icmp eq i32 %add42, 0
  br i1 %cmp43, label %if.then44, label %if.else47

if.then44: ; preds = %while.end
  %rem45 = srem i32 %result.0, 7
  %add46 = add i32 %rem45, 1
  br label %return

if.else47: ; preds = %while.end
  %cmp48 = icmp slt i32 -2147483648, %result.0
  br i1 %cmp48, label %if.then49, label %if.else52

if.then49: ; preds = %if.else47
  %sub50 = sub i32 %result.0, -2147483648
  %mul51 = mul i32 %sub50, 2
  br label %return

if.else52: ; preds = %if.else47
  %add53 = add i32 1073741823, %result.0
  br label %return

return: ; preds = %if.else52, %if.then49, %if.then44
  %retval.0 = phi i32 [ %add46, %if.then44 ], [ %mul51, %if.then49 ], [ %add53, %if.else52 ]
  ret i32 %retval.0
}

