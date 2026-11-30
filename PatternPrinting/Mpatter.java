package PatternPrinting;
import java.util.Scanner;
public class Mpatter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){
            //part1
        for(int col=1;col<=n-row;col++){
            System.out.print("  ");
        }
        for(int col=1;col<=2*row-1;col++){
            if(row==1)System.out.print("* ");
            else{
                if(col==1||col==2*row-1)System.out.print("* ");
                else System.out.print("  ");
            }}


            for(int col=1;col<=(2*n-2*row+1);col++){
                if(row==n)continue;
                System.out.print("  ");
            }
            for(int col=1;col<=2*row-1;col++){
                if(row==1)System.out.print("* ");
                else{

                    if(col==1||col==2*row-1)System.out.print("* ");

                    else System.out.print("  ");
                }}System.out.println();
        }
        }
    }

