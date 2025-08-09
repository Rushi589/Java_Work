public class CheckEven {
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    public static void main(String[] args) {
        int number = 10;
        System.out.println(number + " is even? " + isEven(number));
    }
}
