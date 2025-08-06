import java.util.*;
public class factFunction{
    public static void fact(int num){
        if(num < 0){
            System.out.println("Invalid number");
            return;
        }
        int fact = 1;
        for(int i = num; i>=1; i--){
            fact = fact*i;
        }
        System.out.println("The factorial of a number is : " + fact);
        return;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();

        fact(num);
    }
}
