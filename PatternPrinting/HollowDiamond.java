package PatternPrinting;
import java.util.Scanner;
public class HollowDiamond {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //1st part
        for(int row=1;row<=n-1;row++){
            for(int col=1;col<=n-row;col++){
                System.out.print("  ");}
            for(int col=1;col<=2*row-1;col++){
                if(row==1)System.out.print("* ");
                else{
                    if(col==1 || col==2*row-1)System.out.print("* ");
                    else System.out.print("  ");}
            }
            System.out.println();
        }
        //2nd part
        for(int row=1;row<=n;row++){
            for(int col=1;col<=row-1;col++){
                System.out.print("  ");
            }
            for(int col=1;col<=2*n-2*row+1;col++){
                if(row==n)System.out.print("* ");
                else {
                    if(col==1 || col==(2*n-2*row+1))System.out.print("* ");
                    else System.out.print("  ");
                }
            }System.out.println();
        }
    }
}
