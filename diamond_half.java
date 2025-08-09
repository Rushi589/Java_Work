//   1
//  2*2
// 3*3*3
//4*4*4*4
import java.util.*;
public class diamond_half {
      
    public static void main(String[] args){

     Scanner sc=new Scanner(System.in); 
     System.out.println("Enter the value of n:");
     int n=sc.nextInt();
     for(int i=1;i<=n;i++){
        for(int j=1;j<=(n-i);j++){
            System.out.print(" ");

        }
        for(int j=1;j<=i;j++){
            System.out.print("*"+" ");
        }
         System.out.println();
        }
     for(int i=n-1;i>=1;i--){
        for(int j=1;j<=(n-i);j++){
            System.out.print(" ");
        }
        for(int j=1;j<=i;j++){

            System.out.print("*"+" ");

        }

        System.out.println();
     }
      


    }

}

