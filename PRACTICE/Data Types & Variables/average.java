// # Find the average of three float numbers.
import java.util.*;
public class average{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the frist Float number:");
        float a = sc.nextFloat();
        System.out.println("Enter the second Float number:");   
        float b = sc.nextFloat();
        System.out.println("Enter the third Float number:");
        float c = sc.nextFloat();
        float average = (a + b + c) / 3;
        System.out.println("The average of the three numbers is: " + average);
    }
}