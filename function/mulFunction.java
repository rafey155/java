import java.util.*;
public class mulFunction{
    public static void mul(int num1, int num2){
        System.out.println("The multiplication of two number is : " + (num1*num2));
        return;
    }

    public static void main(String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the First number");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();

        mul (num1, num2);
    }
}