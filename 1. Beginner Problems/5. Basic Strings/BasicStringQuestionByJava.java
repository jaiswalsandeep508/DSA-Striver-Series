public class BasicStringQuestionByJava {
    public static void main (String args[]) {
        char[] s = {'h', 'e', 'l', 'l', 'o'};

        // reverseStringInPlace(s);
        // checkPalindrome("raC0e0car");
        // largestOddNumberInString("5347");
        // longestCommonPrefix(new String[]{"flower", "flow", "flight"});
        // isomorphicStrings("egg", "add");
        // rotateString1AndcheckEqualsToString2("abcde", "cdeab");
        // validAnagram("anagram", "nagaram");
        frequencySort("tree");
        
    }

    public static void frequencySort(String s) {
        int[] count = new int[256];
        for (char c : s.toCharArray()) {
            count[c]++;
        }

        StringBuilder sb = new StringBuilder();
        while (true) {
            int maxCount = 0;
            char maxChar = 0;
            for (int i = 0; i < count.length; i++) {
                if (count[i] > maxCount) {
                    maxCount = count[i];
                    maxChar = (char) i;
                }
            }
            if (maxCount == 0) {
                break;
            }
            sb.append(maxChar);

            count[maxChar] = 0;
        }

        System.out.println("Frequency sorted string: " + sb.toString());
    }

    
    public static void validAnagram(String s, String t) {
        if (s.length() != t.length()) {
            System.out.println("Strings are not anagrams.");
            return;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                System.out.println("Strings are not anagrams.");
                return;
            }
        }

        System.out.println("Strings are anagrams.");
    }

    public static void rotateString1AndcheckEqualsToString2(String s1, String s2) {
        if (s1.length() != s2.length()) {
            System.out.println("Strings are not equal after rotation.");
            return;
        }

        String concatenated = s1 + s1;

        if (concatenated.contains(s2)) {
            System.out.println("Strings are equal after rotation.");
        } else {
            System.out.println("Strings are not equal after rotation.");
        }
    }

    public static void isomorphicStrings(String s, String t) {
        if (s.length() != t.length()) {
            System.out.println("Strings are not isomorphic.");
            return;
        }

        int[] mapS = new int[256];
        int[] mapT = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);

            if (mapS[charS] != mapT[charT]) {
                System.out.println("Strings are not isomorphic.");
                return;
            }

            mapS[charS] = i + 1;
            mapT[charT] = i + 1;
        }

        System.out.println("Strings are isomorphic.");
    }
    


    public static void longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            System.out.println("Longest common prefix: \"\"");
            return;
        }

        String prefix = strs[0];

        if (prefix == null) {
            System.out.println("Longest common prefix: \"\"");
            return;
        }

        for (int i = 0; i < prefix.length(); i++) {

            for (int j = 1; j < strs.length; j++) {

                if (strs[j] == null ||
                    i >= strs[j].length() ||
                    prefix.charAt(i) != strs[j].charAt(i)) {

                    prefix = prefix.substring(0, i);
                    System.out.println("Longest common prefix: \"" + prefix + "\"");
                    return;
                }
            }
        }

        System.out.println("Longest common prefix: \"" + prefix + "\"");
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
