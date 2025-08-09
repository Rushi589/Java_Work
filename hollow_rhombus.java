import java.util.*;
public class hollow_rhombus {
    
 public static void main(String[]args){
   Scanner sc=new Scanner(System.in);

   System.out.println("Enter the value of n:");

   int n=sc.nextInt();

   for(int i=1;i<=n+1;i++){
    for(int j=1;j<=n-i+1;j++)
    
    {
        System.out.print(" ");
    }
    
    for(int j=1;j<=2*n;j++){
     if((i==1 && j>n) || (i==n+1 && j<=n) || (i+j==n+2) || (i+j==2*n+1) ){
    
        System.out.print("*");}
     else{
        
        System.out.print(" ");
     }
    

    }
    for(int j=0;j<=n;j++){
    System.out.print(" ");
   }
    System.out.println();
   }

 }
}
