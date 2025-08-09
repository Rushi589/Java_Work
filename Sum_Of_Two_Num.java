import java.util.Scanner;

class first_class{

 public static void main(String []args){

  try (//Scanner sc=new Scanner(System.in);
       //String name=sc.next();
       //System.out.print(name);
        //int sum=0;     
     Scanner sc = new Scanner(System.in)) {
      System.out.println("enter  first number:");
        int num1=sc.nextInt();

        System.out.println("Enter second number:");
        int num2=sc.nextInt();
        
        
        int sum=num1+num2;

        System.out.println("The sum Of Two Numbers IS:"+sum);
     }

     


          

  }
}