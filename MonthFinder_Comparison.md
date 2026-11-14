# Month Finder: Switch vs. Array
1. Original Finder -- the first program uses a `switch` statement. Each `case` represents a month number and contains the corresponding month name
2. Optimized Finder -- this program stores all 12 month name in a `String` array. It then uses the entered number to access the corresponding array element

## Comparison:
### 1. Programming concept
- uses `switch-case`
- uses an array with `if-else`

### 2. Storage of month names
- each month is written separately inside its respective case
- but in optimized version all 12 months names are stored in a single `String` array

### 3. Finding the month

- Matches the entered number with a particular case
- Uses `nonths[MonthNum - 1]` to retrieve the month

### 4. Handling valid input

- Executes the matching case
- Checks whether the number is between 1 and 12 before accessing the array

### 5. Handling invalid input

- uses `default`
- but for optimized code we used `else`

### 6. Code length

- for the original code it is longer because it contains 12 separate cases and one print statement per case which also lead tp repeated statements
- but for the optimized code it is shorter because it uses one array and one print statement

### 7. Maintainability

- The original code requires editing the corresponding case to change a month name
- but for the optimized code the requirements editing the corresponding array element

### 8. Main Difference

- `switch` approach explicitly describes what to do for each possible input
- array approach stores the month names in an ordered collection and uses the input number to retrieve the appropriate value
- array approach is more concise for this particular problem because every valid input simply maps to a month name

## Time and Space Complexity
For both programs, there are only 12 possible months, so the amount of work is bounded by a small constant
### Time Complexity
For switch case there is fixed set of 12 cases
and for the array case the time complexity will also be same because accessing an array element by index takes constant time
> O(1)

### Space Complexity
For the `switch` case auxiliary space for the input variable and Scanner
and for the array approach the space complexity will also remain same
because space for this fixed 12-element array, which is constant-sized
> O(1)

> Both approaches have constant time complexity for this problem. The array approach is shorter and easier to maintain, but it is not necessarily faster in a meaningful way.
>> Complexity describes how the work or memory grows as input size changes. Since this program always handles 12 months, both approaches have constant complexity

## Which Approach is better
The array approach is better
because:
1. It avoids writing 12 separate cases
2. All month names are stored in one place
3. It uses a single statement to retrieve and print the required month
4. It is easy to maintain if a stored value needs to be changed
5. It demonstrates a useful real-world pattern: using an index to retrieve data from an array

`switch` is not wrong or outdated. It is good choice when different input values require different operations, rather than simply retrieving a corresponding value
but the array version is a cleaner solution for retrieving a value from a fixed, ordered list

## Advantages
### Switch approach

- Easy to understand when learning `switch-case`
- Each month has an explicitly written case
- `default` block provides a straightforward way to handle unmatched values
- Useful when different values need different actions

### Array approach

- Stores all month names in one place
- Uses one statement to retrieve and print any valid month
- Less repetitive code
- Easy to update an array element
- Demonstrates how array indexing can be used to retrieve data

## Disadvantages
### Switch approach

- Requires a separate case for every month
- Repeats the `System.out.println()` statement
- Becomes lengthy when there are many possible values
- Updating the list means editing individual cases

### Array approach

- Requires an understanding of arrays and zero-based indexing
- The `monthNum - 1` calculation may be confusing initially
- Input validation is necessary to prevent invalid array access
- Less suitable when each input requires a completely different operation

