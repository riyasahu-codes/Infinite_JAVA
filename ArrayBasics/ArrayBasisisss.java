package ArrayBasics;
import java.util.Arrays;
public class ArrayBasisisss {
    public static void main(String[] args){
        //declare
        int arr[];    //   int [] arr;
        //allocation
        int[] ar= new int[5];

        // Initialization
        int [] mark =new int[]{1,3,4,2};   //int[] m = new int[]{1,2,3};
        //Accesing element
//        System.out.println(mark[0]);
//        System.out.println(mark[1]);
//        System.out.println(mark[2]);

        //by loop
        //int n=mark.length;
//        for(int i=0;i<=mark.length-1;i++) {
//            System.out.println(mark[i]);
//        }
        //by for each
//        for(int val:mark){
//            System.out.println(val);
//        }
        System.out.println(Arrays.toString(mark));
    }
}
