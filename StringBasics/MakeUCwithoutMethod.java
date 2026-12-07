package StringBasics;
import java.util.Scanner;
public class MakeUCwithoutMethod {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        char[]arr = new char[st.length()];
        for(int i=0;i<st.length();i++){
            char ch = st.charAt(i);
            if(ch>='a' && ch<='z'){
                ch = (char) (ch-32);
            }
            arr[i] =ch;

        }
         for(char c : arr){
        System.out.print(c);
         }

    }
}
