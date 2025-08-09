import java.util.*;

public class day_display {
    
   public static void main(String []args){
    
    Scanner sc=new Scanner(System.in);
    
    
    System.out.println("Enter The Day:");
    String day=sc.nextLine();

    switch(day.toLowerCase()){

        case "monday":
          
          System.out.println("It's Monday");

          break;

        case "tuesday":

          System.out.println("It's Tuesday");

          break;

        case "wednesday":
          
          System.out.println("It's Wednesday");

          break;

        case "thursday":
          
          System.out.println("It's Thursday");

          break;

        case "friday":
          
          System.out.println("It's Friday");

          break;

        case "saturday":
          
          System.out.println("It's Saturday");

          break;

        case "sunday":
          
          System.out.println("It's Sunday");

          break;

        default:
          
          System.out.println("Enter Valid Day");

        break;  
    }



   }

}
