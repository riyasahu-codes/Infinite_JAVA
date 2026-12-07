package StringBasics;
//Length of String with using .length();
public class LengthofString {
    public static void main(){
        String s = "Jawani hai Deewani";
        System.out.println(s.length()); //just for checking
        char[]arr = s.toCharArray();
        int count =0;
        for(char ch:arr){
            count++;
    }
        System.out.println(count);

}}
