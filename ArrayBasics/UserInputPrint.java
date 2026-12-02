package ArrayBasics;
import java.util.Scanner;
public class UserInputPrint {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         int[] arr = new int[5];
         //for printing
         for(int i=0;i<=arr.length-1;i++){
             arr[i] =sc.nextInt();
         }
         //for print
        for(int val:arr){
            System.out.print(val+" ");
        }

    }
}
