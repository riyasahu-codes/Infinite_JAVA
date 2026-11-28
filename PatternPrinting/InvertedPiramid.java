package PatternPrinting;
import java.util.Scanner;
public class InvertedPiramid {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       for(int row=1;row<=n;row++){
           for(int sap=1;sap<=row-1;sap++){
               System.out.print("  ");
           }
           for(int co=1;co<=(2*n-2*row-1);co++){
               System.out.print("* ");
           }
           System.out.println();
       }
   }
}
