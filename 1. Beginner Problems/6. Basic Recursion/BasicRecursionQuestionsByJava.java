public class BasicRecursionQuestionsByJava {
    public static void main(String[] args) {
        // 1. Sum of First N Numbers
        System.out.println("Sum of numbers: " + sumOfNumbers(4));
    }

    public static int sumOfNumbers(int n){
        if(n == 0){
            return 0;
        }

        return n + sumOfNumbers(n - 1);
    }
}
