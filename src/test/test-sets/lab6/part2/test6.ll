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
  br i1 %cmp, label %while.body, label %while.end14

while.body: ; preds = %while.cond
  br label %while.cond1

while.cond1: ; preds = %if.end, %while.body
  %divisor.0 = phi i32 [ 2, %while.body ], [ %add, %if.end ]
  %mul = mul i32 %divisor.0, %divisor.0
  %cmp2 = icmp sle i32 %mul, %current_num.0
  br i1 %cmp2, label %while.body3, label %while.end

while.body3: ; preds = %while.cond1
  %rem = srem i32 %current_num.0, %divisor.0
  %cmp4 = icmp eq i32 %rem, 0
  br i1 %cmp4, label %if.then, label %if.end

if.then: ; preds = %while.body3
  br label %while.end

if.end: ; preds = %while.body3
  %add = add i32 %divisor.0, 1
  br label %while.cond1

while.end: ; preds = %if.then, %while.cond1
  %is_prime.0 = phi i32 [ 0, %if.then ], [ 1, %while.cond1 ]
  %cmp5 = icmp eq i32 %is_prime.0, 1
  br i1 %cmp5, label %if.then6, label %if.else

if.then6: ; preds = %while.end
  %add7 = add i32 %total_primes.0, %current_num.0
  %cmp8 = icmp sgt i32 %current_num.0, 10
  br i1 %cmp8, label %if.then9, label %if.end11

if.then9: ; preds = %if.then6
  %add10 = add i32 %prime_counter.0, 1
  br label %if.end11

if.end11: ; preds = %if.then9, %if.then6
  %prime_counter.1 = phi i32 [ %add10, %if.then9 ], [ %prime_counter.0, %if.then6 ]
  br label %if.end12

if.else: ; preds = %while.end
  %sub = sub i32 %prime_counter.0, 1
  br label %if.end12

if.end12: ; preds = %if.else, %if.end11
  %total_primes.1 = phi i32 [ %add7, %if.end11 ], [ %total_primes.0, %if.else ]
  %prime_counter.2 = phi i32 [ %prime_counter.1, %if.end11 ], [ %sub, %if.else ]
  %add13 = add i32 %current_num.0, 1
  br label %while.cond

while.end14: ; preds = %while.cond
  br label %while.cond15

while.cond15: ; preds = %if.end24, %while.end14
  %even_fib_sum.0 = phi i32 [ 0, %while.end14 ], [ %even_fib_sum.1, %if.end24 ]
  %fib_count.0 = phi i32 [ 1, %while.end14 ], [ %add26, %if.end24 ]
  %fib_b.0 = phi i32 [ 1, %while.end14 ], [ %add25, %if.end24 ]
  %fib_a.0 = phi i32 [ 0, %while.end14 ], [ %fib_b.0, %if.end24 ]
  %cmp16 = icmp slt i32 %fib_count.0, 15
  br i1 %cmp16, label %while.body17, label %while.end27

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

while.end27: ; preds = %while.cond15
  br label %while.cond28

while.cond28: ; preds = %if.end38, %while.end27
  %fact_counter.0 = phi i32 [ 1, %while.end27 ], [ %fact_counter.1, %if.end38 ]
  %factorial.0 = phi i32 [ 1, %while.end27 ], [ %mul31, %if.end38 ]
  %cmp29 = icmp sle i32 %fact_counter.0, 5
  br i1 %cmp29, label %while.body30, label %while.end39

while.body30: ; preds = %while.cond28
  %mul31 = mul i32 %factorial.0, %fact_counter.0
  %rem32 = srem i32 %fact_counter.0, 2
  %cmp33 = icmp eq i32 %rem32, 0
  br i1 %cmp33, label %if.then34, label %if.else36

if.then34: ; preds = %while.body30
  %add35 = add i32 %fact_counter.0, 2
  br label %if.end38

if.else36: ; preds = %while.body30
  %add37 = add i32 %fact_counter.0, 1
  br label %if.end38

if.end38: ; preds = %if.else36, %if.then34
  %fact_counter.1 = phi i32 [ %add35, %if.then34 ], [ %add37, %if.else36 ]
  br label %while.cond28

while.end39: ; preds = %while.cond28
  %cmp40 = icmp sgt i32 %total_primes.0, %even_fib_sum.0
  br i1 %cmp40, label %if.then41, label %if.else43

if.then41: ; preds = %while.end39
  %sub42 = sub i32 %factorial.0, %prime_counter.0
  br label %if.end50

if.else43: ; preds = %while.end39
  %cmp44 = icmp slt i32 %total_primes.0, %even_fib_sum.0
  br i1 %cmp44, label %if.then45, label %if.else47

if.then45: ; preds = %if.else43
  %add46 = add i32 %factorial.0, %prime_counter.0
  br label %if.end49

if.else47: ; preds = %if.else43
  %mul48 = mul i32 %prime_counter.0, 2
  br label %if.end49

if.end49: ; preds = %if.else47, %if.then45
  %final_result.0 = phi i32 [ %add46, %if.then45 ], [ %mul48, %if.else47 ]
  br label %if.end50

if.end50: ; preds = %if.end49, %if.then41
  %final_result.1 = phi i32 [ %sub42, %if.then41 ], [ %final_result.0, %if.end49 ]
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
  br i1 %cmp60, label %if.then61, label %if.else63

if.then61: ; preds = %if.else58
  %sub62 = sub i32 %final_result.2, 5
  br label %if.end65

if.else63: ; preds = %if.else58
  %sub64 = sub i32 %final_result.2, 1
  br label %if.end65

if.end65: ; preds = %if.else63, %if.then61
  %final_result.3 = phi i32 [ %sub62, %if.then61 ], [ %sub64, %if.else63 ]
  br label %if.end66

if.end66: ; preds = %if.end65, %if.then56
  %final_result.4 = phi i32 [ %div57, %if.then56 ], [ %final_result.3, %if.end65 ]
  br label %while.cond51

while.end67: ; preds = %while.cond51
  ret i32 %final_result.2
}

