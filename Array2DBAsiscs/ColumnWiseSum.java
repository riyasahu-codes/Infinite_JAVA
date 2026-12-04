package Array2DBAsiscs;

public class ColumnWiseSum {
    static void main(String[] args) {
        int[][]arr={{2, 3, 4}, {5, 6, 7}, {5, 6,7}};
        for(int j=0;j<arr[0].length;j++) {
            int sum=0;
            for(int i=0;i<arr.length;i++){
                sum += arr[i][j];
            }
            System.out.println("column"+j+"sum is: "+sum);
        }
    }
}
