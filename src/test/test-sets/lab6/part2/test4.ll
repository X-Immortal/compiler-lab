; ModuleID = 'module'
source_filename = "module"

@INT_MAX = constant i32 2147483647
@INT_MIN = constant i32 -2147483648

define i32 @main() {
entry:
  br label %while.cond

while.cond: ; preds = %if.end40, %entry
  %result.0 = phi i32 [ 0, %entry ], [ %result.8, %if.end40 ]
  %counter.0 = phi i32 [ 0, %entry ], [ %add41, %if.end40 ]
  %c.0 = phi i32 [ -1, %entry ], [ %c.2, %if.end40 ]
  %b.0 = phi i32 [ 1, %entry ], [ %b.1, %if.end40 ]
  %a.0 = phi i32 [ 2147483647, %entry ], [ %a.1, %if.end40 ]
  %cmp = icmp slt i32 %counter.0, 5
  br i1 %cmp, label %while.body, label %while.end

while.body: ; preds = %while.cond
  %add = add i32 %a.0, %b.0
  %cmp1 = icmp sgt i32 %add, 2147483647
  br i1 %cmp1, label %if.then, label %if.end

if.then: ; preds = %while.body
  %sub = sub i32 %result.0, 10
  %add2 = add i32 %c.0, 1
  br label %if.end

if.end: ; preds = %if.then, %while.body
  %result.1 = phi i32 [ %sub, %if.then ], [ %result.0, %while.body ]
  %c.1 = phi i32 [ %add2, %if.then ], [ %c.0, %while.body ]
  %mul = mul i32 %a.0, 2
  %cmp3 = icmp sle i32 %mul, -2147483648
  br i1 %cmp3, label %if.then4, label %if.end5

if.then4: ; preds = %if.end
  %div = sdiv i32 %result.1, 2
  br label %if.end5

if.end5: ; preds = %if.then4, %if.end
  %result.2 = phi i32 [ %div, %if.then4 ], [ %result.1, %if.end ]
  %cmp6 = icmp ne i32 %c.1, 0
  br i1 %cmp6, label %if.then7, label %if.end17

if.then7: ; preds = %if.end5
  %rem = srem i32 %result.2, %c.1
  %cmp8 = icmp eq i32 %rem, 0
  br i1 %cmp8, label %if.then9, label %if.else

if.then9: ; preds = %if.then7
  %add10 = add i32 %result.2, 1
  br label %if.end16

if.else: ; preds = %if.then7
  %div11 = sdiv i32 %result.2, %c.1
  %cmp12 = icmp slt i32 %div11, -5
  br i1 %cmp12, label %if.then13, label %if.end15

if.then13: ; preds = %if.else
  %mul14 = mul i32 %result.2, 2
  br label %if.end15

if.end15: ; preds = %if.then13, %if.else
  %result.3 = phi i32 [ %mul14, %if.then13 ], [ %result.2, %if.else ]
  br label %if.end16

if.end16: ; preds = %if.end15, %if.then9
  %result.4 = phi i32 [ %add10, %if.then9 ], [ %result.3, %if.end15 ]
  br label %if.end17

if.end17: ; preds = %if.end16, %if.end5
  %result.5 = phi i32 [ %result.4, %if.end16 ], [ %result.2, %if.end5 ]
  %cmp19 = icmp eq i32 0, %result.5
  br i1 %cmp19, label %if.then20, label %if.end22

if.then20: ; preds = %if.end17
  %add21 = add i32 %result.5, 1
  br label %if.end22

if.end22: ; preds = %if.then20, %if.end17
  %result.6 = phi i32 [ %add21, %if.then20 ], [ %result.5, %if.end17 ]
  %sub23 = sub i32 %a.0, %b.0
  %cmp24 = icmp sge i32 %sub23, 2147483647
  br i1 %cmp24, label %if.then25, label %if.else27

if.then25: ; preds = %if.end22
  %sub26 = sub i32 %result.6, 100
  br label %if.end33

if.else27: ; preds = %if.end22
  %mul28 = mul i32 %c.1, 3
  %cmp29 = icmp sle i32 %mul28, -2147483643
  br i1 %cmp29, label %if.then30, label %if.end32

if.then30: ; preds = %if.else27
  %add31 = add i32 %result.6, 5
  br label %if.end32

if.end32: ; preds = %if.then30, %if.else27
  %result.7 = phi i32 [ %add31, %if.then30 ], [ %result.6, %if.else27 ]
  br label %if.end33

if.end33: ; preds = %if.end32, %if.then25
  %result.8 = phi i32 [ %sub26, %if.then25 ], [ %result.7, %if.end32 ]
  %a.1 = phi i32 [ -1073741824, %if.then25 ], [ %a.0, %if.end32 ]
  %mul34 = mul i32 %counter.0, 4
  %cmp35 = icmp sgt i32 %mul34, 7
  br i1 %cmp35, label %if.then36, label %if.else38

if.then36: ; preds = %if.end33
  %sub37 = sub i32 %b.0, 2
  br label %if.end40

if.else38: ; preds = %if.end33
  %add39 = add i32 %c.1, 3
  br label %if.end40

if.end40: ; preds = %if.else38, %if.then36
  %c.2 = phi i32 [ %c.1, %if.then36 ], [ %add39, %if.else38 ]
  %b.1 = phi i32 [ %sub37, %if.then36 ], [ %b.0, %if.else38 ]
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

