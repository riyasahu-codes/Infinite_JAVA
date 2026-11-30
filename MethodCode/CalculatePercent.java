package MethodCode;
//(obtained/total)*100
import java.util.Scanner;
public class CalculatePercent {
    static double getPersent(int obtained,int total){
        double calci = (obtained/(double)total)*100;
        //type casting bcz int int divisor gib=ves int return type
        return calci;
    }
    public static void main(String[] args){
      Scanner sc =new Scanner(System.in);
      int obtained = sc.nextInt();
      System.out.println(getPersent(obtained,500));
    }
}
