import java.util.*;
public class solid_rhombus {
    
 public static void main(String[]args){
   Scanner sc=new Scanner(System.in);

   System.out.println("Enter the value of n:");

   int n=sc.nextInt();

   for(int i=1;i<=n+1;i++){
    for(int j=1;j<=n-i+1;j++){
        System.out.print(" ");
    }
    for(int k=1;k<=n;k++){
        
        System.out.print("*");
    }
    for(int l=0;l<=n;l++){
    System.out.print(" ");
   }
    System.out.println();
   }

 }

}
