package Array2DBAsiscs;
import java.util.Arrays;
import java.util.Scanner;
public class TakeUserCol {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//        int arr[][]= new int[3][];
//        arr[0]= new int[4];
//        arr[1]=new int[3];
//        arr[2]=new int[1];
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                arr[i][j]=sc.nextInt();
//            }
//        }
//        System.out.println(Arrays.deepToString(arr));

        // we want to take num of col from user;
        int[][] arr = new int[3][];
        for(int i=0;i<arr.length;i++){
            int col = sc.nextInt();
            arr[i]=new int[col];
            for(int j =0;j<arr[i].length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.print(Arrays.deepToString(arr));

    }
}
