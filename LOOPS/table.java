import java.util.*;
public class table{
    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        for(int i =1; i<=10; i++){
            sum = i*n;
             System.out.println("2 X " +  i  + "="  + sum );
        }
       
    }
}