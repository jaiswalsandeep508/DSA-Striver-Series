import java.util.Arrays;

public class BasicRecursionQuestionsByJava {
    public static void main(String[] args) {
        // 1. Sum of First N Numbers
        // System.out.println("Sum of numbers: " + sumOfNumbers(4));  //Functional recursion

        // 2. Factorial
        // factorial(5,1);  //Parametrized recursion

        // 3. Sum of Array Elements II
        // sumOfArrayElements(new int[] {1,2,4,1},0,0); //Parametrized Recursion


        // 4. Reverse a String I 
        // reverseString(new char[] {'h','e','l','l','o'},0,4);

        // 5. Check if String is Palindrome or Not
        // checkPalindrome(new char[] {'a','b','b','a'},0,3,true);

        // 6. Check if a Number is Prime or Not
        // checkPrime(4,2);

        // 7. Reverse an array 2
        // reverseArray(new int[]{1,2,3,4,5}, 0,4);

        // 8. Check if the Array is Sorted II
        // checkSortedArray(new int[] {1,2,3,6,5} ,0,4);

        // 9. Sum of Digits in a Given Number
        // sumOfDigits(-2,0);

        // 10. Fibonacci Number
        System.out.println(fibonacci(5));

    }

    public static int fibonacci(int n) {
        
        if(n<=1) return n;

        return fibonacci(n-1)+fibonacci(n-2);
    }

    public static void sumOfDigits(int n,int sum){

        if(n==0) {
            System.out.println(sum);
            return;
        }

        int rem = n%10;
        sum = sum+rem;
        n=n/10;

        sumOfDigits(n, sum);
    }

    public static void checkSortedArray(int[] arr, int i, int size) {

        if(i == size) {
            System.out.println(true);
            return;
        }
        
        if(arr[i] > arr[i+1]) {
            System.out.println(false);
            return;
        }

        checkSortedArray(arr, i+1, size);
    }

    public static void reverseArray(int[] arr,int left,int right){
        if(left>=right) {
            System.out.println(Arrays.toString(arr));
            return;
        }

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        reverseArray(arr, left+1, right-1);
    }

    public static void checkPrime(int n, int i){


        if (n <= 1) {
            System.out.println("Not Prime");
            return;
        }

        if(i>n/i){
            System.out.println("Prime number ");
            return;
        }

        if(n%i == 0){
            System.out.println("Not Prime");
            return;
        }

        checkPrime(n, i+1);
    }

    public static void checkPalindrome(char[] s,int left, int right,boolean flag){

        if(left>=right || !flag) {
            if(!flag) {
                System.out.println(flag);
            } else System.out.println(flag);
            return;      
        }

        if(s[left] != s[right]) flag=false;

        checkPalindrome(s, left+1, right-1, flag);
    }

    public static void reverseString(char[] s,int left,int right){

        if(left>=right) {
            System.out.println(s);   
            return;
        }

        char temp = s[left];
        s[left] = s[right];
        s[right] = temp;

        reverseString(s, ++left, --right);
    }

    public static void sumOfArrayElements(int [] arr,int i, int sum){
        if(i>arr.length-1){
            System.out.println(sum);
            return;
        }

        sumOfArrayElements(arr, i+1, sum+arr[i]);
    }

    public static void factorial(int n,int fact){
        if(n==0) {
            System.out.println(fact);
            return;
        }

        factorial(n-1, fact*n);
    }

    public static int sumOfNumbers(int n){
        if(n == 0){
            return 0;
        }

        return n + sumOfNumbers(n - 1);
    }
}
