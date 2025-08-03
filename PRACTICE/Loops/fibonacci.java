import java.util.*;
public class fabonacci{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of series: ");
        int num = sc.nextInt();

        int n1=0, n2=1, sum=0;
        System.out.print("The Serise is :  " + n1 +" "+ n2+ " ");
        for(int i =2; i<num; i++){
            int next = n1+n2;
            System.out.print(next+ " ");
            n1=n2;
            n2=next;
        }
        
    }
}