public class IsPalindrome {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // String input1 = "A man, a plan, a canal: Panama";
        // String input2 = "race a car";
        String input3 = "0P";

        // System.out.println("Is Palindrome? " + sol.isPalindrome(input1)); // true
        // System.out.println("Is Palindrome? " + sol.isPalindrome(input2)); // false
        System.out.println("Is Palindrome? " + sol.isPalindrome(input3)); // false
    }
}

class Solution {
    public boolean isPalindrome(String s) {
        if (s.length() < 1) return false;

        s = s.toLowerCase();
        StringBuilder filtered = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) { // only lowercase letters a-z
                filtered.append(c);
            }
        }

        String cleaned = filtered.toString();
        String reversed = filtered.reverse().toString();

        return cleaned.equals(reversed);
    }
}