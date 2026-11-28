package PatternPrinting;
import java.util.Scanner;
public class AlphabatEtoA {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       int n =sc.nextInt();
//       for(int row=1;row<=n;row++){
//           for(char col='E';col>'E'-row;col--){
//               System.out.print(col+" ");
//           }
//           System.out.println();
//       }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                int a = n-j;
                char b='A';
                int c =a+b;
                System.out.print((char)c+" ");
            }
            System.out.println();
        }
    }
}

