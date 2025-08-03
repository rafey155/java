import java.util.*;
public class reverseStr{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number String which you want to reverse");
        int num = sc.nextInt();
        int rev = 0;
        while(num != 0){
            int rem  = num % 10;
            rev = rev * 10 + rem ;
            num = num / 10;
        }
        System.out.println("The revrese number is " + rev);
    }

}