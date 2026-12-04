package Array2DBAsiscs;

public class RowWiseSum {
    public static void main(String[] args) {


    int[][] arr = {{2, 3, 4}, {5, 6, 7}, {5, 6}};
    for(int i=0;i<arr.length;i++){
        int sum =0;
        for(int j=0;j<arr[i].length;j++){
            sum += arr[i][j];
        }
        System.out.println("row"+i+"sum is: "+sum);
    }
}}
