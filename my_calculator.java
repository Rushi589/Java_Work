import java.util.*;
public class my_calculator {
    
    public static void main(String[]args){

       Scanner sc=new Scanner(System.in);

       System.out.println("Enter The First Number:");
       float num1=sc.nextFloat();

       System.out.println("Enter The Second Number:");
       float num2=sc.nextFloat();
       
       sc.nextLine();

       System.out.println("Enter the operation(+,-,*,/):");

       char operator=sc.nextLine().charAt(0);

       float result;

       switch (operator) {
        case '+':
            
            result=num1+num2;
            System.out.println("the sum is:"+result);
            
            break;
       
        case '-':

            result=num1-num2;
            System.out.println("the difference is:"+result);

            break;

        case '*':

            result=num1*num2;
            System.out.println("the difference is:"+result);

            break;

        case '/':

            result=num1/num2;
            System.out.println("the difference is:"+result);
            break;

        default:

            System.out.println("Enter VAlid Operator");
            break;
       }




       


    }

}
