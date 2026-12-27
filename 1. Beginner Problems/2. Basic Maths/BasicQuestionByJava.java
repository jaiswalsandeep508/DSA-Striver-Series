public class BasicQuestionByJava {
    public static void main(String[] args) {
        // noOfDigits(0);
        noOfOddDigits(123456789);
    }

    public static void noOfDigits(int n) {
        int count = 0;
        n = Math.abs(n);
        if(n == 0) {
            count = 1;
        }
        while(n >0) {
            count++;
            n = n/10;
        }
        System.out.println(count);
    }

    public static void noOfOddDigits(int n) {
        int count = 0;
        n = Math.abs(n);
        if(n == 0) {
            count = 1;
        }
        while(n > 0) {
            if((n % 10) % 2 != 0) {
                count++;
            }
            n = n / 10;
        }
        System.out.println(count);
    }
}
