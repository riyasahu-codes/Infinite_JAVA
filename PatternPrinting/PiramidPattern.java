package PatternPrinting;
import java.util.Scanner;
public class PiramidPattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){
            for(int sap=1;sap<=n-row;sap++){
                System.out.print("  ");
            }
            for(int col=1;col<=2*row-1;col++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
