# Swapping Two Numbers 
Swapping two number is a concept that involves exchanging the values stored in two variables

## 1. Using a Third Variable
This is the simplest and most commonly recommended approach for swapping.
It uses an additional variable, commonly called a temporary variable(temp), to temporarily store the value of one of the original variables
- store the value of the first variable in a temporary variable
- assign the value of the second variable to the first variable
- assign the value stored in the temporary variable to the second variable

### Advantages
- Simple and easy to understand
- Highly readable and maintainable
- No risk of arithmetic overlow
- Works with different primitive data types when the temporary variable is declared with the appropriate type
- Suitable for real-world application development

### Disadvantages
- Requires an additional temporary variable
- Uses a small amount of additional storage for the temporary value

### Time Complexity - `O(1)`
### Space Complexity - `O(1)`

---

## 2. Without a Third Variable 
## Addition and Subtraction
This approach swaps two numbers without declaring an additional variable
It uses basic arithmetic operations to exchange the values of two variables
- add both the numbers and store their sum in the first variable
- subtract the second number from the updated first number and store the result in the second variable
- subtract the updated second number from the first number and store the result in first variable
1. num1 = 10 + 20 = 30 and num2 = 20
2. num1 = 30 and num2 = 30 - 20 = 10
3. num1 = 30 - 10 = 20 and num2 = 10

### Advantages

- Does not require a third variable
- Uses basic mathematical operations
- Help strengthen understanding of arithmetic logic

### Disadvantages
- Can cause integer overflow when the sum exceeds the maximum value supported by the data type
- Less readable than temporary variable approach
- Requires multiple arithmetic operations
- Not recommended for situations involving potentially large integer values

> the rand of the int data type is: min = -2,147,483648 and max = 2,147,483648
> If the sum of two integers exceeds this range, Java's integer arithmetic wraps around, potentially producing an incorrect swapping result

### Time Complexity - `O(1)`
### Space Complexity - `O(1)`

---
## 3. XOR Bitwise Operator
This approach uss the XOR (Exclusive OR) bitwise operator to swap two numbers without requiring an additional variable
XOR operator compares the corresponding binary bits of two numbers
- returns 0 when both bits are identical
- returns 1 when both bits are different

### XOR Properties
1. number XORed with itself always results in zero
2. XORing any number with zero leaves its value unchanged
3. the order of operands does not affect the result
4. grouping operands differently does not change the result

### Working
**num1** = 10 = 01010 and **num2** = 20 = 10100

1. 10^20 = 01010^10100 = 11110 = 30
2. 30^20 = 11110^10100 = 01010 = 10
3. 30^10 = 11110^01010 = 10100 = 20

### Advantages
- Does not require an additional temporary variable
- Avoids arithmetic overflow
- Helps develop an understanding of bitwise operations
- Useful for learning bit manipulation techniques

### Disadvantages

- Less readable than the temporary variable approach
- Can be difficult for beginners to understand
- Does not provide a meaningful practical performance advantage over using a temporary variable
- Applicable only to integral types that support bitwise XOR

### Time Complexity - `O(1)`
### Space Complexity - `O(1)`

---
## Comparison
- Third Variable - uses an extra variable to preserve a value
- Addition/Subtraction - uses mathematical operations and is vulnerable to integer overflow
- XOR - uses binary bit manipulation instead of arithmetic operations
