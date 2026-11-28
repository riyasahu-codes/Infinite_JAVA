package PatternPrinting;
import java.util.Scanner;
public class HollowPiramid {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){   //for rows
            for(int col=1;col<=n-row;col++){       //for spaces
                System.out.print("  ");
            }
            for(int col=1;col<=2*row-1;col++){    //for *
                if(row==1 || row==n)
                System.out.print("* ");   //print * only in 1&n
            else{
               if(col==1 ||col==(row*2-1)){   //Print * only in 1&last col
                   System.out.print("* ");
               }
               else System.out.print("  "); //other space
            }
            }
            System.out.println();
        }

    }
}
