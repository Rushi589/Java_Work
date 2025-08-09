import java.util.*;
public class fibonacci {
   
    public static void main(String[]args){

       Scanner sc=new Scanner(System.in);
       
       System.out.println("Enter the number:");
       int num=sc.nextInt();

       
       
        if (num < 0) {
            System.out.println("Enter a valid number");
        } else if (num == 0) {
            System.out.println("The Fibonacci number is: 0");
        } else if (num == 1) {
            System.out.println("The Fibonacci number is: 1");
        } else {
            int a = 0, b = 1;
            int fib = 0;
            for (int i = 2; i <= num; i++) {
                fib = a + b;
                a = b;
                b = fib;
            }

            System.out.println("Fibonacci is"+fib);



    }

    }
}