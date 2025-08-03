// # Write a program to swap two numbers using a temporary variable.
import java.util.*;
public class swap{
    public static void main(String[]args){
        int a = 24;
        int b = 45;
        int temp;
        System.out.println("Before Swaping: a =" + a + ", B = " + b);
        temp = a;
        a = b;
        b = temp;
        System.out.println("After Swaping: a =" + a + ", B = " + b);        
    }
}