package BasicMaths;

import java.util.Scanner;
public class PrintLastDig {

    static void printlast(int num){
        while(num!=0){
            int lastDig = num%10;
            System.out.println(lastDig);
            num/=10;
        }}
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        printlast(num);


        }

}
