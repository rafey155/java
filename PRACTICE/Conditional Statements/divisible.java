import java.util.*;
public class divisible{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check fro divisiblety by 5 & 11!");
        int num =sc.nextInt();
        if(num % 5 == 0){
            System.out.println("The number is divisble by 5 ");
        }
        else if(num % 11 == 0){
            System.out.println("The nummber is divisble by 11");
        }else{
        System.out.println("The number is not divisble by both");
     }
     }
}