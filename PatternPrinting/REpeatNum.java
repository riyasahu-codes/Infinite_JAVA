package PatternPrinting;
import java.util.Scanner;
public class REpeatNum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){
            //part1
            for(int col=1;col<=n-row;col++){
                System.out.print("  ");
            }
            //part2
            for(int col=1;col<=row;col++){
                System.out.print(col+" ");
            }
            //part3
            for(int col=row-1;col>=1;col--){
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}
