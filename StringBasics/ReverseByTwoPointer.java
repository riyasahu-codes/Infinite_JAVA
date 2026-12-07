package StringBasics;

public class ReverseByTwoPointer {
    public static void main(){
        String str = "JAVA";
        char[]arr=str.toCharArray();
        int start = 0;
        int end = arr.length-1;

       while(start<end){
           char temp = arr[start];
           arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println(new String(arr));

// worst way to solve it
//          String reverse="";
//          //here we take onr empty string
//          for(int i=str.length()-1;i>=0;i--){
//              //and we start to store element from last to fisrt in that empty string
//              char ch = str.charAt(i);   //store that char
//              reverse+=ch;   //concate char into empty string
//          }
//        System.out.println(reverse);  //at the end print kr dega

    }
}
