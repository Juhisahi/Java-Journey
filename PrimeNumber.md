# Prime Number
Prime number is a whole number greater than 1 that has exactly two positive factors:
- 1 and number itself
- 0, 1 and negative numbers are not prime numbers

## Approach 1: Check Divisibility from 1 to n
- checks every integer from 1 through num
- prime number has exactly two positive divisors, so counting its divisors tells us whether it is prime
- uses `count` variable to count how many divisors the number has
- check divisors using `num % i == 0`
- number is prime only if its divisor count is exactly 2
- does not use break, so it checks all numbers even after finding a divisor

        int count = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.println(num + " is a prime number");
        } else {
            System.out.println(num + " is not a prime number");
        }
### Advantages:
- Very easy to understand
- Demonstrates the meaning of factors and divisibility
- Uses a simple counter and loop
- Closely follows the mathematical definition of a prime number

### Disadvantages:

- Checks 1 and num, even though those two divisors are expected
- Performs unnecessary iterations
- Does not stop early when a divisor is found
- Is inefficient for large numbers

**Time Complexity** -- O(n)  the loop can run n times

**Space Complexity** -- O(1)  only a fixed number of variables are used

---
## Approach 2: Checks Divisibility from 2 to n - 1
- prime number is divisible by 1 and itself. We do not need to test either of those values
- start checking from 2 instead of 2
- stops at `num - 1` instead of checking `num` itself
- does not count divisors, it uses a Boolean variable `isPrime`
- initially assumes the number is prime
- if any number divides `num` completely, it changes `isPrime` to false
- uses `break` to stop checking as soon as a divisor is found

        boolean isPrime = num > 1;

        for (int i = 2; i < num && isPrime; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(num + " is a prime number");
        } else {
            System.out.println(num + " is not a prime number");
        }
### Advantages

- Avoids checking 1 and `num`
- Uses a Boolean variable, which expresses the result clearly
- Can stop early when it finds a divisor
- Is simpler and more efficient than counting all divisors from 1 to `num`

### Disadvantages

- Still checks more possible divisors than necessary
- For a prime number, it checks every value from 2 through `num - 1`
- Its worst case running time is still linear O(n)

**Time Complexity** -- O(n)  in worst case. A composite number may finish earlier if a small divisor is found, but a prime number requires checking the full loop range

**Space Complexity** -- O(1)

---
## Approach 3: Check Divisibility from 2 to √n
this is the optimized approach 
- starts checking from 2
- checks divisibility only up to the square root of `num`
- uses the mathematical concept that every composite number has at least one factor less than or equal to its square root
- uses `isPrime` instead of counting divisors
- uses break when a divisor is found
- uses `i <= num / i` to avoid unnecessary square-root calculations and multiplication overflow

`i <= num / i` for positive integers, this is a safe way to express the square-root boundary without calculating a square root or ,multiplying `i * i` 
this condition is equivalent to `i * i <= num` mathematically, but avoids the possibility of integer overflow in `i * i`

        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= num / i; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(num + " is a prime number");
        } else {
            System.out.println(num + " is not a prime number");
        }
**loop** :
- starts with 2 because 1 divides every integer
- `i <= num / i` continue only while `i` is at or below the square-root boundary
- `num % i == 0` checks whether `i` divides `num` without a remainder
- `isPrime = false` a divisor was found so the number is not prime
- `break` stop immediately, one divisor is enough to prove the number is composite

### Advantages:
- Checks only up to the square root of up to the number
- Much faster than the first two approaches for large inputs
- Uses `break` to stop as soon as a divisor is found
- Uses constant extra space
- Avoids multiplication overflow by using `i <= num / i`

### Disadvantages
- Requires understanding why checking only up to the square root is sufficient.
- The loop condition may be less immediately intuitive to beginners.
- It is still not the fastest possible method for testing very large numbers; more advanced algorithms are used for that.

**Time Complexity** -- O(√n)  in the worse case

**Space Complexity** -- O(1)

## Final Conclusion
The main improvement from one approach to the next is:
1. Approach 1 → Approach 2: Stop counting all divisors. Instead, find just one divisor and use break to stop the loop.
2. Approach 2 → Approach 3: Don't check all numbers up to n - 1. Check only up to √n, because checking beyond the square root is unnecessary.
3. Approach 3: Combines fewer iterations, early termination, and constant extra space.