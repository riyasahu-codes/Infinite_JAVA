package PatternPrinting;
import java.sql.SQLOutput;
import java.util.Scanner;
public class Pattern4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){   //outer loop for row
            for(int sap=1;sap<=n-row;sap++){    //for space
                System.out.print("  ");
            }
            for(int col=1;col<=n;col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
