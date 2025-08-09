import java.util.*;
public class table {
  
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Table number:");
        int num=sc.nextInt();
        int table=1;
        for(int i=1;i<11;i+=1){

            table=num*i;
            System.out.println(table);
        }
    }
    
}
