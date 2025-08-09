import java.util.*;
public class factorial {
   
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        
        
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        
        int result=1;
        if(num==0 || num==1){

            System.out.println("The factorial is:"+result);


         }

        else{

         for(int i=num;i>=1;i-=1){

          result=result*i;
          
         }
        System.out.println("the fcatorial is:"+result); 
        }
    }

}
