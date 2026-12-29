public class BasicStringQuestionByJava {
    public static void main (String args[]) {
        char[] s = {'h', 'e', 'l', 'l', 'o'};

        // reverseStringInPlace(s);
        // checkPalindrome("raC0e0car");
        largestOddNumberInString("5347");
    }

    public static void largestOddNumberInString(String num) {
        int i = num.length() - 1;
        while (i >= 0) {
            if ((num.charAt(i) - '0') % 2 != 0) {
                System.out.println("Largest odd number in string: " + num.substring(0, i + 1));
                return;
            }
            i--;
        }
        System.out.println("No odd number found in the string.");
    }

    public static void checkPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        boolean isPalindrome = true;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println("Is palindrome: " + isPalindrome);
    }

    public static void reverseStringInPlace(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
        System.out.println("Reversed string in place: " + new String(s));
    }
}
