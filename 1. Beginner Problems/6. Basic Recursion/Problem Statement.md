------------------------------------------1. Sum of First N Numbers ---------------------------------------------
Given an integer N, return the sum of first N natural numbers. Try to solve this using recursion.

Example 1:
Input : N = 4

Output : 10

Explanation : first four natural numbers are 1, 2, 3, 4.

Sum is 1 + 2 + 3 + 4 => 10.


------------------------------------------2. Factorial of a Given Number ---------------------------------------------
Given a non-negative integer n, return its factorial as a 64-bit integer.

For positive n, n! is the product of the integers from 1 through n. By definition, 0! = 1.

Example 1:
Input : n = 3

Output : 6

Explanation : Factorial = 1 * 2 * 3 => 6


------------------------------------------3. Sum of Array Elements II ---------------------------------------------
Sum of Array Elements II
Given an array nums, find the sum of elements of array using recursion.

Example 1:
Input : nums = [1, 2, 3]

Output : 6

Explanation : The sum of elements of array is 1 + 2 + 3 => 6.


------------------------------------------4. Reverse a String I ---------------------------------------------
Reverse a String I
Given an input string as an array of characters, write a function that reverses the string.

Example 1:
Input : s = ["h", "e", "l", "l", "o"]

Output : ["o", "l", "l", "e", "h"]

Explanation : The given string is s = "hello" and after reversing it becomes s = "olleh".


------------------------------------------5. Check if String is Palindrome or Not ---------------------------------------------
Given a string s, return true if the string is a palindrome, otherwise false.

A string is called palindrome if it reads the same forward and backward. Compare characters exactly: uppercase and lowercase letters are different.

Example 1:
Input : s = "hannah"

Output : true

Explanation : The string when reversed is --> "hannah", which is same as original string , so we return true.



------------------------------------------6. Check if a Number is Prime or Not ---------------------------------------------
Given an integer num, return true if it is prime otherwise false.

A prime number is a number that is divisible only by 1 and itself.

Example 1:
Input : num = 5

Output : true

Explanation : The factors of 5 are 1 and 5 only.

So it satisfies the prime number condition.


------------------------------------------7. Reverse an array 2 ---------------------------------------------
Given an array nums of n integers, return reverse of the array.

Example 1:
Input : nums = [1, 2, 3, 4, 5]

Output : [5, 4, 3, 2, 1]


------------------------------------------8. Check if the Array is Sorted II ---------------------------------------------
Given an array nums of n integers, return true if the array nums is sorted in non-decreasing order or else false.

Example 1:
Input : nums = [1, 2, 3, 4, 5]

Output : true

Explanation : For all i (0 <= i < 4, using zero-based indices) it holds nums[i] <= nums[i+1], hence it is sorted and we return true.


------------------------------------------9. Sum of Digits in a Given Number ---------------------------------------------
Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.

Example 1:
Input : num = 529

Output : 7

Explanation : In first iteration the digits sum will be = 5 + 2 + 9 => 16

In second iteration the digits sum will be 1 + 6 => 7.

Now single digit is remaining , so we return it.


------------------------------------------10. Fibonacci Number ---------------------------------------------
The Fibonacci numbers, commonly denoted F(n) form a sequence, called the Fibonacci sequence, such that each number is the sum of the two preceding ones, starting from 0 and 1. That is,

F(0) = 0, F(1) = 1
F(n) = F(n - 1) + F(n - 2), for n > 1.
Given n, calculate F(n).

Example 1:
Input : n = 2

Output : 1

Explanation : F(2) = F(1) + F(0) => 1 + 0 => 1.