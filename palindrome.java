public class palindrome {
    public static boolean isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equalsIgnoreCase(reversed);
    }

    public static void main(String[] args) {
        String word = "madam";
        System.out.println("Is palindrome? " + isPalindrome(word));
    }
}

