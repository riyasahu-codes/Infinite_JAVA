package BasicMaths;
public class ReverseNum {
    public static void main(String[] args) {
        int num = 101;
        int temp =num;
        int rev = 0;
        while (num != 0) {
            int lastDig = num % 10;
            num/=10;
            rev = (rev * 10) + lastDig;
        }
        //System.out.print(rev);
        if(rev==temp) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
    }
}
