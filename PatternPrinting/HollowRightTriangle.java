package PatternPrinting;
import java.util.Scanner;
public class HollowRightTriangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++ ){
           for(int col=1;col<=row;col++){
               if(row==1 || row==2 || row==n)System.out.print("* "); // for* in each column
               else{
                 if(col==1 || col==row){
                       System.out.print("* "); //for * in only 1st and last column
                   }
                 else System.out.print("  ");  //for space in middle
               }
           }
           System.out.println();
        }
    }
}
