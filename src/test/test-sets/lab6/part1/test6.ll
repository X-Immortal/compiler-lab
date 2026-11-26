; ModuleID = 'module'
source_filename = "module"

define i32 @main() {
entry:
  %retval = alloca i32
  %prime_counter = alloca i32
  %current_num = alloca i32
  %max_check = alloca i32
  %total_primes = alloca i32
  %fib_a = alloca i32
  %fib_b = alloca i32
  %fib_temp = alloca i32
  %fib_count = alloca i32
  %even_fib_sum = alloca i32
  %factorial = alloca i32
  %fact_num = alloca i32
  %fact_counter = alloca i32
  %is_prime = alloca i32
  %divisor = alloca i32
  %final_result = alloca i32
  store i32 0, i32* %retval
  store i32 0, i32* %prime_counter
  store i32 2, i32* %current_num
  store i32 50, i32* %max_check
  store i32 0, i32* %total_primes
  store i32 0, i32* %fib_a
  store i32 1, i32* %fib_b
  store i32 1, i32* %fib_count
  store i32 0, i32* %even_fib_sum
  store i32 1, i32* %factorial
  store i32 5, i32* %fact_num
  store i32 1, i32* %fact_counter
  br label %while.cond

while.cond: ; preds = %if.end12, %entry
  %0 = load i32, i32* %current_num
  %1 = load i32, i32* %max_check
  %cmp = icmp slt i32 %0, %1
  br i1 %cmp, label %while.body, label %while.end14

while.body: ; preds = %while.cond
  store i32 1, i32* %is_prime
  store i32 2, i32* %divisor
  br label %while.cond1

while.cond1: ; preds = %if.end, %while.body
  %2 = load i32, i32* %divisor
  %3 = load i32, i32* %divisor
  %mul = mul i32 %2, %3
  %4 = load i32, i32* %current_num
  %cmp2 = icmp sle i32 %mul, %4
  br i1 %cmp2, label %while.body3, label %while.end

while.body3: ; preds = %while.cond1
  %5 = load i32, i32* %current_num
  %6 = load i32, i32* %divisor
  %rem = srem i32 %5, %6
  %cmp4 = icmp eq i32 %rem, 0
  br i1 %cmp4, label %if.then, label %if.end

if.then: ; preds = %while.body3
  store i32 0, i32* %is_prime
  br label %while.end

if.end: ; preds = %while.body3
  %7 = load i32, i32* %divisor
  %add = add i32 %7, 1
  store i32 %add, i32* %divisor
  br label %while.cond1

while.end: ; preds = %if.then, %while.cond1
  %8 = load i32, i32* %is_prime
  %cmp5 = icmp eq i32 %8, 1
  br i1 %cmp5, label %if.then6, label %if.else

if.then6: ; preds = %while.end
  %9 = load i32, i32* %total_primes
  %10 = load i32, i32* %current_num
  %add7 = add i32 %9, %10
  store i32 %add7, i32* %total_primes
  %11 = load i32, i32* %current_num
  %cmp8 = icmp sgt i32 %11, 10
  br i1 %cmp8, label %if.then9, label %if.end11

if.then9: ; preds = %if.then6
  %12 = load i32, i32* %prime_counter
  %add10 = add i32 %12, 1
  store i32 %add10, i32* %prime_counter
  br label %if.end11

if.end11: ; preds = %if.then9, %if.then6
  br label %if.end12

if.else: ; preds = %while.end
  %13 = load i32, i32* %prime_counter
  %sub = sub i32 %13, 1
  store i32 %sub, i32* %prime_counter
  br label %if.end12

if.end12: ; preds = %if.else, %if.end11
  %14 = load i32, i32* %current_num
  %add13 = add i32 %14, 1
  store i32 %add13, i32* %current_num
  br label %while.cond

while.end14: ; preds = %while.cond
  br label %while.cond15

while.cond15: ; preds = %if.end24, %while.end14
  %15 = load i32, i32* %fib_count
  %cmp16 = icmp slt i32 %15, 15
  br i1 %cmp16, label %while.body17, label %while.end27

while.body17: ; preds = %while.cond15
  %16 = load i32, i32* %fib_a
  %rem18 = srem i32 %16, 2
  %cmp19 = icmp eq i32 %rem18, 0
  br i1 %cmp19, label %if.then20, label %if.else22

if.then20: ; preds = %while.body17
  %17 = load i32, i32* %even_fib_sum
  %18 = load i32, i32* %fib_a
  %add21 = add i32 %17, %18
  store i32 %add21, i32* %even_fib_sum
  br label %if.end24

if.else22: ; preds = %while.body17
  %19 = load i32, i32* %even_fib_sum
  %20 = load i32, i32* %fib_a
  %div = sdiv i32 %20, 2
  %sub23 = sub i32 %19, %div
  store i32 %sub23, i32* %even_fib_sum
  br label %if.end24

if.end24: ; preds = %if.else22, %if.then20
  %21 = load i32, i32* %fib_a
  %22 = load i32, i32* %fib_b
  %add25 = add i32 %21, %22
  store i32 %add25, i32* %fib_temp
  %23 = load i32, i32* %fib_b
  store i32 %23, i32* %fib_a
  %24 = load i32, i32* %fib_temp
  store i32 %24, i32* %fib_b
  %25 = load i32, i32* %fib_count
  %add26 = add i32 %25, 1
  store i32 %add26, i32* %fib_count
  br label %while.cond15

while.end27: ; preds = %while.cond15
  br label %while.cond28

while.cond28: ; preds = %if.end38, %while.end27
  %26 = load i32, i32* %fact_counter
  %27 = load i32, i32* %fact_num
  %cmp29 = icmp sle i32 %26, %27
  br i1 %cmp29, label %while.body30, label %while.end39

while.body30: ; preds = %while.cond28
  %28 = load i32, i32* %factorial
  %29 = load i32, i32* %fact_counter
  %mul31 = mul i32 %28, %29
  store i32 %mul31, i32* %factorial
  %30 = load i32, i32* %fact_counter
  %rem32 = srem i32 %30, 2
  %cmp33 = icmp eq i32 %rem32, 0
  br i1 %cmp33, label %if.then34, label %if.else36

if.then34: ; preds = %while.body30
  %31 = load i32, i32* %fact_counter
  %add35 = add i32 %31, 2
  store i32 %add35, i32* %fact_counter
  br label %if.end38

if.else36: ; preds = %while.body30
  %32 = load i32, i32* %fact_counter
  %add37 = add i32 %32, 1
  store i32 %add37, i32* %fact_counter
  br label %if.end38

if.end38: ; preds = %if.else36, %if.then34
  br label %while.cond28

while.end39: ; preds = %while.cond28
  store i32 0, i32* %final_result
  %33 = load i32, i32* %total_primes
  %34 = load i32, i32* %even_fib_sum
  %cmp40 = icmp sgt i32 %33, %34
  br i1 %cmp40, label %if.then41, label %if.else43

if.then41: ; preds = %while.end39
  %35 = load i32, i32* %factorial
  %36 = load i32, i32* %prime_counter
  %sub42 = sub i32 %35, %36
  store i32 %sub42, i32* %final_result
  br label %if.end50

if.else43: ; preds = %while.end39
  %37 = load i32, i32* %total_primes
  %38 = load i32, i32* %even_fib_sum
  %cmp44 = icmp slt i32 %37, %38
  br i1 %cmp44, label %if.then45, label %if.else47

if.then45: ; preds = %if.else43
  %39 = load i32, i32* %factorial
  %40 = load i32, i32* %prime_counter
  %add46 = add i32 %39, %40
  store i32 %add46, i32* %final_result
  br label %if.end49

if.else47: ; preds = %if.else43
  %41 = load i32, i32* %prime_counter
  %mul48 = mul i32 %41, 2
  store i32 %mul48, i32* %final_result
  br label %if.end49

if.end49: ; preds = %if.else47, %if.then45
  br label %if.end50

if.end50: ; preds = %if.end49, %if.then41
  br label %while.cond51

while.cond51: ; preds = %if.end66, %if.end50
  %42 = load i32, i32* %final_result
  %cmp52 = icmp sgt i32 %42, 0
  br i1 %cmp52, label %while.body53, label %while.end67

while.body53: ; preds = %while.cond51
  %43 = load i32, i32* %final_result
  %rem54 = srem i32 %43, 3
  %cmp55 = icmp eq i32 %rem54, 0
  br i1 %cmp55, label %if.then56, label %if.else58

if.then56: ; preds = %while.body53
  %44 = load i32, i32* %final_result
  %div57 = sdiv i32 %44, 2
  store i32 %div57, i32* %final_result
  br label %if.end66

if.else58: ; preds = %while.body53
  %45 = load i32, i32* %final_result
  %rem59 = srem i32 %45, 4
  %cmp60 = icmp eq i32 %rem59, 1
  br i1 %cmp60, label %if.then61, label %if.else63

if.then61: ; preds = %if.else58
  %46 = load i32, i32* %final_result
  %sub62 = sub i32 %46, 5
  store i32 %sub62, i32* %final_result
  br label %if.end65

if.else63: ; preds = %if.else58
  %47 = load i32, i32* %final_result
  %sub64 = sub i32 %47, 1
  store i32 %sub64, i32* %final_result
  br label %if.end65

if.end65: ; preds = %if.else63, %if.then61
  br label %if.end66

if.end66: ; preds = %if.end65, %if.then56
  br label %while.cond51

while.end67: ; preds = %while.cond51
  %48 = load i32, i32* %final_result
  ret i32 %48
}

