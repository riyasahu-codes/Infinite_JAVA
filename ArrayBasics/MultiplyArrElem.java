package ArrayBasics;
import java.util.Scanner;
public class MultiplyArrElem {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [] arr= new int[5];
        int multy =1;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            multy*= arr[i];
        }
        System.out.println(multy);
    }
}
