import java.util.*;
public class numComp{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        if(a == b){
            System.out.println("Both numbers are equal: " + a + " and " + b);
        }
        else if(a< b){
            System.out.println("First number is smaller:" + a + " and second number is larger: " + b);
        }
        else{
            System.out.println("First number is larger: " + a + " and second number is smaller: " + b);
        }
        

    }
}