package PatternPrinting;
import java.util.Scanner;
public class Alphabat {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int row=1;row<=n;row++){
            for(char col='A';col<'A'+row;col++){
                System.out.print(col+" ");
            }
            System.out.println();
        }
    }
}
