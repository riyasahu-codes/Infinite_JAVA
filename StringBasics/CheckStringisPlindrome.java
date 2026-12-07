package StringBasics;

public class CheckStringisPlindrome {
    static String toReverse(String str){
    char[]arr= str.toCharArray();
    int start = 0;
    int end = arr.length-1;
    while(start<end){
        char temp = arr[start];
        arr[start]= arr[end];
        arr[end]=temp;
        start++;
        end--;
    }
    String s = new String(arr);
    return s;
    }
    public static void main(String[] args){
        String str = "Level";
       String a= toReverse(str);
        if(a.equalsIgnoreCase(str)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }

    }
}
