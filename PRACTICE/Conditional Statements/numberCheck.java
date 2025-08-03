import java.util.*;
public class numberCheck{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the Number");
        int num = sc.nextInt();
        if (num == 0 ){
            System.out.println("The Number is Zero " + num);
        }else if( num > 0 ){
            System.out.println("The number is positive");
        }else{
            System.out.println("The number is negative");
        }

    }
}