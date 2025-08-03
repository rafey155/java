// # Calculate the sum of two integers entered by the user.
import java.util.*;
public class integreSum{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first Number:");
        int a = sc.nextInt();
        System.out.println("Enter the second Number:");
        int b = sc.nextInt();
        int sum = a+b;
    System.out.println("The sum of two input number is : " + sum);
    }
}