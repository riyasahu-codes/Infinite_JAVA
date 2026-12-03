package ArrayBasics;
public class MinNum {
    public static void main(String[] args){
        int [] arr= {3,4,5,8,9,1};
            int min = arr[0];
            for(int i=1;i<arr.length;i++){
                if(arr[i]<min){
                    min = arr[i];
                }
            }
        System.out.print(min);
        }
    }

