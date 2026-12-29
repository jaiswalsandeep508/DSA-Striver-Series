public class BasicStringQuestionByJava {
    public static void main (String args[]) {
        char[] s = {'h', 'e', 'l', 'l', 'o'};

        reverseStringInPlace(s);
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
