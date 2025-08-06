import java.util.*;
public class hollowRectange{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int rows = sc.nextInt();
         System.out.println("Enter the number of columns: ");
        int colum = sc.nextInt();
        for(int i =1; i<=rows; i++){
            for(int j =1; j<=colum; j++){
                if(i==1 || i == rows || j==1 || j == colum){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
         
    }
}




        for(int i =1; i<=row; i++){
            for (int j =1; j<=column; j++){
                if(i == 1 || i == row || j == 1 || j == column){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
        }
        System.out.println();
    }
}