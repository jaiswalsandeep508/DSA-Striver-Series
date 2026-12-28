public class BasicQuestionByJava {
    public static void main(String[] args) {
        // noOfDigits(0);
        // noOfOddDigits(123456789);
        // reverseNumber(1534236469);
        // checkPalindrome(12321);
        // largestDigit(-1234567);
        // factorial(5);
        // isArmstrong(153);
        // isPerfectNumber(28);
        // isPrime(6);
        // countNumberOfPrimes(10);
        // gcd(4, 6);
        // lcm(4,6);
        printDivisors(12);
    }

    // public static void printDivisors(int n) {
    //     for(int i = 1; i <= n; i++) {
    //         if(n % i == 0) {
    //             System.out.print(i + " ");
    //         }
    //     }
    // }

    // public static void printDivisors(int n) {
    //     for (int i = 1; i * i <= n; i++) {
    //         if (n % i == 0) {
    //             System.out.print(i + " ");

    //             if (i != n / i) {
    //                 System.out.print(n / i + " ");
    //             }
    //         }
    //     }
    // }

    public static void printDivisors(int n) {

        // Print smaller divisors
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }

        // Print larger divisors
        for (int i = (int) Math.sqrt(n); i >= 1; i--) {
            if (n % i == 0 && i != n / i) {
                System.out.print(n / i + " ");
            }
        }
    }

    public static void lcm(int a, int b) {
        int gcdValue = gcdHelper(a, b);
        int lcmValue = (a * b) / gcdValue;
        System.out.println(lcmValue);
    }

    public static int gcdHelper(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // public static void gcd(int a, int b) {
    //     while (b != 0) {
    //         int temp = b;
    //         b = a % b;
    //         a = temp;
    //     }
    //     System.out.println(a);
    // }

    // public static void gcd(int a, int b) {
    //     if (b == 0) {
    //         System.out.println(a);
    //         return;
    //     }
    //     gcd(b, a % b);
    // }

    public static void gcd(int a, int b) {
        while (a>0 && b>0) {
            if (a > b) {
                a = a % b;
            } else {
                b = b % a;
            }
        }
        if (a == 0) {
            System.out.println(b);
        } else {
            System.out.println(a);
        }
    }

    public static void countNumberOfPrimes(int n) {
        int count = 0;
        for(int i = 2; i <= n; i++) {
            if(isPrimeHelper(i)) {
                count++;
            }
        }
        System.out.println(count);
    }

    public static boolean isPrimeHelper(int n) {
        if(n <= 1) {
            return false;
        }
        for(int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void isPrime(int n) {
        if(n <= 1) {
            System.out.println("Not Prime");
            return;
        }
        for(int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0) {
                System.out.println("Not Prime");
                return;
            }
        }
        System.out.println("Prime");
    }

    public static void isPerfectNumber(int n) {
        int sum = 0;
        for(int i = 1; i <= n/2; i++) {
            if(n % i == 0) {
                sum += i;
            }
        }
        if(sum == n) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not Perfect Number");
        }
    }
    
    public static void isArmstrong(int n) {
        int originalNumber = n;
        int sum = 0;
        int digits = 0;
        n = Math.abs(n);

        int temp = n;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }

        if (originalNumber == sum) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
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
