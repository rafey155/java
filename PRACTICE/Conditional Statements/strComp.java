import java.util.*;
public class strComp{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the first string");
        String s1 = sc.next();
         System.out.println("Enter the Second string");
        String s2 = sc.next();
        if(s1.equalsIgnoreCase(s2)){
            System.out.println("Both strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }
    }

}