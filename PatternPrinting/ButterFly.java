package PatternPrinting;
import java.util.Scanner;
public class ButterFly {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //upper body
        for(int row=1;row<=n;row++){
            //part1
            for(int col=1;col<=row;col++){
                System.out.print("* ");
            }
            //part2
            for(int col=1;col<=(n-row)*2;col++){
                System.out.print("  ");
            }
            //part3
            for(int col =1;col<=row;col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        //lower body
        for(int row=1;row<=n;row++){
            //part1
            for(int col=1;col<=(n-row)+1;col++){
                System.out.print("* ");
            }
            //part2
            for(int col=1;col<=(2*row)-2;col++){
                System.out.print("  ");
            }
            //part3
            for(int col=1;col<=(n-row)+1;col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
