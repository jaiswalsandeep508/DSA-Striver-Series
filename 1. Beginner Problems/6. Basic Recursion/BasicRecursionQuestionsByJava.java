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
        checkPalindrome(new char[] {'a','b','b','a'},0,3,true);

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
