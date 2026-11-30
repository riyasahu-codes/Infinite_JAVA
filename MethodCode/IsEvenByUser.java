package MethodCode;
import java.util.Scanner;
public class IsEvenByUser {
    static String iseven(int num){
        if(num%2==0) return"Even";
        else return"Odd";
    }
  public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
      System.out.println("Enter the num: ");
        int num=sc.nextInt();
        System.out.println(iseven(num));
    }
}
