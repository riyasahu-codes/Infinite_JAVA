package PatternPrinting;
import java.util.Scanner;
public class Diamond {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // 1st part
        for(int row=1;row<=n;row++){         // row<=n-1 kr skte hai for skipping last we dont need to continue 1st iterattion in 2nd part
            for(int col=1;col<=n-row;col++){
                System.out.print("  ");
            }
        for(int col=1;col<=2*row-1;col++){
            System.out.print("* ");
        }System.out.println();
    }
        //2nd part with skipping 1st itteration
        for(int row=1;row<=n;row++){
            if(row==1)
                continue;
           for(int col=1;col<=row-1;col++){
               System.out.print("  ");
           }
           for(int col=1;col<=2*n-2*row+1;col++){
               System.out.print("* ");
           }
            System.out.println();}
}}
