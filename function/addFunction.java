import java.util.*;
public class addFunction{
    public static void sum(int num1, int num2){
        System.out.println("The sum of the two number is : "  + (num1+num2));
        return;
    }
    
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the frist number");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
 
        sum(num1, num2);
      

    }
}