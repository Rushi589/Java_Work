import java.util.*;
public class loops1 {
    
  public static void main(String[] args){
    
    Scanner sc=new Scanner(System.in);

    System.out.println("Enter the Number for which we have to print sum of our Numbers:");

    int num=sc.nextInt();
    
    int sum=0;

    for(int i=0;i<=num;i+=1){
       
       sum=sum+i;

    }

    System.out.println(sum);

  }
}



