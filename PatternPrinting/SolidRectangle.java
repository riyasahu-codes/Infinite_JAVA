package PatternPrinting;
import java.util.Scanner;
public class SolidRectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){
            for(int col=1;col<=n+2;col++){    //for(int col=1;col<=5;col++)
                 System.out.print("* ");
            }
            System.out.println();
        }
    }
}
