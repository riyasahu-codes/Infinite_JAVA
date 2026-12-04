package ArrayBasics;

public class LinearSearch {
    static void main(String[] args) {
        int[]arr ={10,40,30,20,60};
        int target = 30;
        int index =-1;  //inderx abhhi find nhi hua hai
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                index = i;
            }
        }
        if(index!=-1) System.out.println("Element is found in : "+index);
        else System.out.println("Element isn't Found.");

    }
}
