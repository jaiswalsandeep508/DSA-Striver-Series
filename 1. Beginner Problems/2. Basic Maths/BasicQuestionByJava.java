public class BasicQuestionByJava {
    public static void main(String[] args) {
        // noOfDigits(0);
        // noOfOddDigits(123456789);
        // reverseNumber(1534236469);
        // checkPalindrome(12321);
        // largestDigit(-1234567);
        factorial(5);
    }

    public static void factorial(int n) {
        long fact = 1;
        for(int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println(fact);
    }

    public static void largestDigit(int n) {
        int largest = 0;
        n = Math.abs(n);
        if (n == 0) {
            largest = 0;
        }
        while (n > 0) {
            int digit = n % 10;
            if (digit > largest) {
                largest = digit;
            }
            n = n / 10;
        }
        System.out.println(largest);
    }

    public static void checkPalindrome(int n) {
        int originalNumber = n;
        long rev = 0;
        long newNumber = Math.abs((long) n);

        while (newNumber > 0) {
            rev = rev * 10 + newNumber % 10;
            newNumber = newNumber / 10;
        }

        if (n < 0) {
            rev = -rev;
        }

        if (originalNumber == rev) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }

    public static void reverseNumber(int n) {
        long rev = 0;
        long newNumber = Math.abs((long) n);

        while (newNumber > 0) {
            rev = rev * 10 + newNumber % 10;
            newNumber = newNumber / 10;
        }

        if (n < 0) {
            rev = -rev;
        }

        System.out.println(rev);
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
