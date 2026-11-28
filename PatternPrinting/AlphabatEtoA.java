package PatternPrinting;
import java.util.Scanner;
public class AlphabatEtoA {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       int n =5;
       for(int row=1;row<=n;row++){
           for(char col='E';col>'E'-row;col--){
               System.out.print(col+" ");
           }
           System.out.println();
       }
    }
}
