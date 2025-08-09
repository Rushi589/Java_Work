import java.util.*;

public class sum_function {
    public static int mysum(int a,int b){
      int sum=a+b;
      return sum;
    }
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);

        System.out.println("Enter first number");
        int a=sc.nextInt();
        System.out.println("Enter second number");
        int b=sc.nextInt();

        int result=mysum(a,b);
        System.out.println(result);
    
}
}
