package PatternPrinting;
import java.util.Scanner;
public class HollowSquare {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       for(int row=1;row<=n;row++){
           for(int col=1;col<=n+2;col++){
               if(row==1 || row==n){
                   System.out.print("* ");
               }
               else{
                   if(col==1 || col==n+2)System.out.print("* ");
                   else System.out.print("  ");
               }
           }
           System.out.println();
       }
   }
}
