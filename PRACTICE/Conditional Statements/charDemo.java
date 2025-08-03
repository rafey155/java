import java.util.*;
public class charDemo{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the character");
        char a = sc.next().charAt(0);
        if(a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u'){
            System.out.println("The character is vowel: " + a);

        }else{
            System.out.println("The character is consonent: " + a);
        }
    }
}