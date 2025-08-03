import java.util.*;

public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your grade below: ");
        int grade = sc.nextInt();

        if (grade > 90) {
            System.out.println("A+");
        } else if (grade > 80 && grade <= 90) {
            System.out.println("B");
        } else if (grade > 70 && grade <= 80) {
            System.out.println("C");
        } else {
            System.out.println("Fail");
        }
    }
}
