import java.util.*;
public class greeting{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of your choise: ");
        int choise = sc.nextInt();
        switch(choise){
            case 1:
            System.out.println("Hello, World!");
            break;
            case 2:
            System.out.println("Welcome user");
            break;
            case 3:
            System.out.println("Bonjorno, Mondo!");
            break;
            default:
            System.out.println("Invalid choice, please try again.");
        }
  }
}