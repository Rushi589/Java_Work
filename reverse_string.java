public class reverse_string {
    
    public static String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public static void main(String[] args) {
        String text = "Hello";
        System.out.println("Reversed: " + reverseString(text));
    }
}


