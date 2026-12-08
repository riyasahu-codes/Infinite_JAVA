package BasicMaths;
import java.util.Scanner;
public class LCMbyBroutForce {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int Lcm = Math.max(a,b);
        //bcs kisi bhi num ka lcm un num me jo badha num hota hai
        // usse kabhi chhota nhi ho skta
        while(true){
            if(Lcm%a==0 && Lcm%b==0){
                break;
            }
            Lcm++;
        }
        System.out.println(Lcm);

    }
}
