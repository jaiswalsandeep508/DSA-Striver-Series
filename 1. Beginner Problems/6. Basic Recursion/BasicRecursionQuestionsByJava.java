public class BasicRecursionQuestionsByJava {
    public static void main(String[] args) {
        // 1. Sum of First N Numbers
        // System.out.println("Sum of numbers: " + sumOfNumbers(4));  //Functional recursion

        // 2. Factorial
        factorial(5,1);  //Parametrized recursion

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
