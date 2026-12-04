package Array2DBAsiscs;

public class Array2DBAsiscs {
    public static void main(String[] args){
        //declaration
     //   int[][]arr;   // int[] arr[];   or int arr[][];
        // allocation
    //    arr = new int[4][4];
        //initialization
        int aaar[][]={ {1,2,3},
                       {4,5,6},       //balanced 2D array
                       {7,8,9}
                              };
        for(int i=0;i<aaar.length;i++){  //for rows
            for(int j=0;j<aaar[i].length;j++){
                System.out.print(aaar[i][j]+" ");
            }
        }
        System.out.println();
        int brr[][] = {{1,2},
                       {2,3,4},         //jagged array jisme col number diff ho
                        {1, 2},
                           {1} };
        for(int i=0;i<brr.length;i++){
            for(int j=0;j<brr[i].length;j++){
                System.out.print(brr[i][j]+" ");
            }
        }

    }
}
