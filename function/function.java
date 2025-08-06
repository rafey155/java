import java.util.*;
public class function{

    // function decleratio
    public static void printMyNane(String name){
        System.out.println(name);
        return;
    }

    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the string");
        String name = sc.next();

        // function calling
        printMyNane(name);
    }
}