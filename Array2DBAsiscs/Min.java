package Array2DBAsiscs;

public class Min {
    public static void main(String[] args){
        int[][] arr ={{1,2,3},{3,5,6},{6,7}};
        int min =arr[0][0];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]<min){
                    min = arr[i][j];
                }
            }
        }
        System.out.println(min);
    }
}
