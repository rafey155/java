import java.util.*;
public class main1 {
    public static void main(String []agrs){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter Your Age: ");
        int age = sc.nextInt();
        if(age>18){
            System.out.println("You are elegible to vote: " + age);
        }else{
            System.out.println("Sorry you are not elegible to vote");
        }
    }
    
   
}