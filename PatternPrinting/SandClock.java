package PatternPrinting;
import java.util.Scanner;
public class SandClock {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //part 1
        for(int row=1;row<=n-1;row++){
            for(int col=1;col<=row-1;col++){
                System.out.print("  ");
            }
            for(int col=1;col<=2*n-2*row+1;col++){
                System.out.print("* ");
            }
            System.out.println();
        }
        //part2
        for(int row=1;row<=n;row++){
            for(int col=1;col<=n-row;col++){
                System.out.print("  ");
            }
            for(int col=1;col<=2*row-1;col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
