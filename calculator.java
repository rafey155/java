import java.util.*;
public class calculator{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number: ");
        int b =sc.nextInt();
        System.out.println("Choose an operatoin which you want to perform:");
        String operation =sc.next();
        switch(operation){
            case "+":
            System.out.println("The sum of two Number is : " + (a+b));
            break; 
            case"-":
            System.out.println("The subtraction of two Number is : " + (a-b));
            break; 
            case "*":
            System.out.println("The Multiplication of two Number is : " + (a*b));
            break; 
            case "/":
            System.out.println("The Division of two Number is : " + ((float)a / b));
            break; 
             case "%":
            System.out.println("The Modulud of two Number is : " + (a%b));
            break; 
            default:
            System.out.println("Invalid operation, please try again.");
        }
    }
}