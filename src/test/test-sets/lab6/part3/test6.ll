; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  br label %while.cond

while.cond: ; preds = %if.end12, %entry
  %total_primes.0 = phi i32 [ 0, %entry ], [ %total_primes.1, %if.end12 ]
  %current_num.0 = phi i32 [ 2, %entry ], [ %add13, %if.end12 ]
  %prime_counter.0 = phi i32 [ 0, %entry ], [ %prime_counter.2, %if.end12 ]
  %cmp = icmp slt i32 %current_num.0, 50
  br i1 %cmp, label %while.cond1, label %while.cond15

while.cond1: ; preds = %while.cond, %if.end
  %divisor.0 = phi i32 [ %add, %if.end ], [ 2, %while.cond ]
  %mul = mul i32 %divisor.0, %divisor.0
  %cmp2 = icmp sle i32 %mul, %current_num.0
  br i1 %cmp2, label %while.body3, label %while.end

while.body3: ; preds = %while.cond1
  %rem = srem i32 %current_num.0, %divisor.0
  %cmp4 = icmp eq i32 %rem, 0
  br i1 %cmp4, label %while.end, label %if.end

if.end: ; preds = %while.body3
  %add = add i32 %divisor.0, 1
  br label %while.cond1

while.end: ; preds = %while.body3, %while.cond1
  %is_prime.0 = phi i32 [ 1, %while.cond1 ], [ 0, %while.body3 ]
  %cmp5 = icmp eq i32 %is_prime.0, 1
  br i1 %cmp5, label %if.then6, label %if.else

if.then6: ; preds = %while.end
  %add7 = add i32 %total_primes.0, %current_num.0
  %cmp8 = icmp sgt i32 %current_num.0, 10
  %add10 = add i32 %prime_counter.0, 1
  %spec.select = select i1 %cmp8, i32 %add10, i32 %prime_counter.0
  br label %if.end12

if.else: ; preds = %while.end
  %sub = sub i32 %prime_counter.0, 1
  br label %if.end12

if.end12: ; preds = %if.else, %if.then6
  %total_primes.1 = phi i32 [ %add7, %if.then6 ], [ %total_primes.0, %if.else ]
  %prime_counter.2 = phi i32 [ %spec.select, %if.then6 ], [ %sub, %if.else ]
  %add13 = add i32 %current_num.0, 1
  br label %while.cond

while.cond15: ; preds = %while.cond, %if.end24
  %even_fib_sum.0 = phi i32 [ %even_fib_sum.1, %if.end24 ], [ 0, %while.cond ]
  %fib_count.0 = phi i32 [ %add26, %if.end24 ], [ 1, %while.cond ]
  %fib_b.0 = phi i32 [ %add25, %if.end24 ], [ 1, %while.cond ]
  %fib_a.0 = phi i32 [ %fib_b.0, %if.end24 ], [ 0, %while.cond ]
  %cmp16 = icmp slt i32 %fib_count.0, 15
  br i1 %cmp16, label %while.body17, label %while.cond28

while.body17: ; preds = %while.cond15
  %rem18 = srem i32 %fib_a.0, 2
  %cmp19 = icmp eq i32 %rem18, 0
  br i1 %cmp19, label %if.then20, label %if.else22

if.then20: ; preds = %while.body17
  %add21 = add i32 %even_fib_sum.0, %fib_a.0
  br label %if.end24

if.else22: ; preds = %while.body17
  %div = sdiv i32 %fib_a.0, 2
  %sub23 = sub i32 %even_fib_sum.0, %div
  br label %if.end24

if.end24: ; preds = %if.else22, %if.then20
  %even_fib_sum.1 = phi i32 [ %add21, %if.then20 ], [ %sub23, %if.else22 ]
  %add25 = add i32 %fib_a.0, %fib_b.0
  %add26 = add i32 %fib_count.0, 1
  br label %while.cond15

while.cond28: ; preds = %while.cond15, %while.body30
  %fact_counter.0 = phi i32 [ %fact_counter.1, %while.body30 ], [ 1, %while.cond15 ]
  %factorial.0 = phi i32 [ %mul31, %while.body30 ], [ 1, %while.cond15 ]
  %cmp29 = icmp sle i32 %fact_counter.0, 5
  br i1 %cmp29, label %while.body30, label %while.end39

while.body30: ; preds = %while.cond28
  %mul31 = mul i32 %factorial.0, %fact_counter.0
  %rem32 = srem i32 %fact_counter.0, 2
  %cmp33 = icmp eq i32 %rem32, 0
  %add35 = add i32 %fact_counter.0, 2
  %add37 = add i32 %fact_counter.0, 1
  %fact_counter.1 = select i1 %cmp33, i32 %add35, i32 %add37
  br label %while.cond28

while.end39: ; preds = %while.cond28
  %cmp40 = icmp sgt i32 %total_primes.0, %even_fib_sum.0
  br i1 %cmp40, label %if.then41, label %if.else43

if.then41: ; preds = %while.end39
  %sub42 = sub i32 %factorial.0, %prime_counter.0
  br label %if.end50

if.else43: ; preds = %while.end39
  %cmp44 = icmp slt i32 %total_primes.0, %even_fib_sum.0
  %add46 = add i32 %factorial.0, %prime_counter.0
  %mul48 = mul i32 %prime_counter.0, 2
  %final_result.0 = select i1 %cmp44, i32 %add46, i32 %mul48
  br label %if.end50

if.end50: ; preds = %if.else43, %if.then41
  %final_result.1 = phi i32 [ %sub42, %if.then41 ], [ %final_result.0, %if.else43 ]
  br label %while.cond51

while.cond51: ; preds = %if.end66, %if.end50
  %final_result.2 = phi i32 [ %final_result.1, %if.end50 ], [ %final_result.4, %if.end66 ]
  %cmp52 = icmp sgt i32 %final_result.2, 0
  br i1 %cmp52, label %while.body53, label %while.end67

while.body53: ; preds = %while.cond51
  %rem54 = srem i32 %final_result.2, 3
  %cmp55 = icmp eq i32 %rem54, 0
  br i1 %cmp55, label %if.then56, label %if.else58

if.then56: ; preds = %while.body53
  %div57 = sdiv i32 %final_result.2, 2
  br label %if.end66

if.else58: ; preds = %while.body53
  %rem59 = srem i32 %final_result.2, 4
  %cmp60 = icmp eq i32 %rem59, 1
  %sub62 = sub i32 %final_result.2, 5
  %sub64 = sub i32 %final_result.2, 1
  %final_result.3 = select i1 %cmp60, i32 %sub62, i32 %sub64
  br label %if.end66

if.end66: ; preds = %if.else58, %if.then56
  %final_result.4 = phi i32 [ %div57, %if.then56 ], [ %final_result.3, %if.else58 ]
  br label %while.cond51

while.end67: ; preds = %while.cond51
  ret i32 %final_result.2
}

