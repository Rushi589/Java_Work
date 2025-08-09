import java.util.*;
public class factorial_function {

    public static int myfactorial(int n){

    if(n<0){
        System.out.println("Invalid number");
        return -1;
    }
    else{
      int fact=1;   
      for(int i=n;i>=1;i--){
        
        fact=fact*i;
     
      }
      return fact;
    }
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n=sc.nextInt();
        if(n==0 || n==1){
            System.out.println("The Factorial is 1");
        }
        else{
            int result=myfactorial(n);
            System.out.println("The FActorial IS:"+result);
        }
    }
    
}

