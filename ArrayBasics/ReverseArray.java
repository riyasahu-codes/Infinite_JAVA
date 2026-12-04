package ArrayBasics;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args){
        int[]arr ={10,20,40,30,60,5};
        System.out.println("Before Reverse: "+Arrays.toString(arr));
         // we use two index start(i) and end(j)
        // and swape each other using temp variable

        int i =0; int j=arr.length-1;
        //loop run jab tak inex i chhota hai last index se
        while(i<j){
            int tem = arr[i];   //storing first element in it
            arr[i]=arr[j];
            arr[j]=tem;
            i++;   //first index ko aage badhao
            j--;   //last wale ko piche le jao

        }

        System.out.println("After Reversing: "+Arrays.toString(arr));
    }
}
