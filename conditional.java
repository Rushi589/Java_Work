import java.util.*;
public class conditional {

    public static void main(String[]args){

        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter Your Age:");
        int age=sc.nextInt();

        if (age>=18) {

            System.out.println("You Are Adult");
            
        }

        else{

            System.out.println("You Are not Adult.you Are Child");
        }



    }
    
}


