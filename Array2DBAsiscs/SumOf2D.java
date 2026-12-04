package Array2DBAsiscs;
import java.util.Scanner;
public class SumOf2D {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int[][] arr = new int[3][2];
    int sum =0;
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[i].length;j++){
            arr[i][j]=sc.nextInt();
            sum+=arr[i][j];
        }
    }
    System.out.print(sum);

    }}
