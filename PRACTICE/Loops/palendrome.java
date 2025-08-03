import java.util.*;
public class palendrome{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number which you want to check : ");
        int num = sc.nextInt();
        int rev = 0;
        int temp = num;
        while(temp != 0){
            int rem = temp % 10;
            rev = rev * 10 + rem;
            temp = temp / 10;
        }
        if(num == rev){
                System.out.println("Number is palendroem");
            }else{
                System.out.println("Number is not palendrem");
            }
    }
}