package StringBasics;
import java.util.Scanner;
public class CheckConstant {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        s =s.toUpperCase();
        int count =0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='A'|| ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                continue;
            }
            else{
                count++;
            }
        }
        System.out.println(count);
    }
}
