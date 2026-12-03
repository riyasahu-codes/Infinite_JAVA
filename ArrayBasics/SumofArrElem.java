package ArrayBasics;
import java.util.Scanner;
public class SumofArrElem {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int [] arr = new int[5];
    int sum =0;
    for(int i=0;i<arr.length;i++){
        System.out.println("Enter the value of index"+i);
        arr[i] = sc.nextInt();
        sum +=arr[i];
    }
        System.out.println("Sum of Arr Elements: ");
        System.out.println(sum);

    }
}
