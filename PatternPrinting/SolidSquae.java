package PatternPrinting;
import java.util.Scanner;
public class SolidSquae {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        for(int row=1;row<=n;row++){ //for row count
             //for column
            for(int col=1;col<=n;col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
