package PatternPrinting;
import java.util.Scanner;
public class AlphabatRepeatPiramid {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){
            for(int col=1;col<=n-row;col++){
                System.out.print("  ");
            }
            for(char col='A';col<'A'+row;col++){
                System.out.print(col+" ");
            }
           for(int col=row-1;col>=1;col--){
               System.out.print((char)('A'+col-1)+" ");

           }
            System.out.println();
        }
    }
}
