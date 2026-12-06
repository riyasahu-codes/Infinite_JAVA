package StringBasics;
import java.util.Scanner;
public class BasicsOfString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //creation
        String str = "Love";    //Literal
        String st = new String("Babar");
        System.out.println(str);
        System.out.println(st);

        // Accessing of Character
        System.out.println(str.length());  // length of string
        System.out.println(str.charAt(0));   //0th index Element
                          //(str.charAt(1));
                          //(str.charAt(2));
                           //(str.charAt(3));

        //immutable
        String name = "Riya";
       // name[0] = 'J';    // not possible to change bcs its string not arrays
        name = "Sahu";
        // only the refernce is chnage to jiya but Riya is still in string poll
        System.out.println(name);

        //concate

        String a ="Suhani";
        //first apporoch-->
//       String b = "Soni";
//        System.out.println(a+b);

        //Second Approch-->
        System.out.println(a.concat(" Soni"));

        //Comparing Strings

        //using == operator (check refence variable refers to the same object)
        String name1 ="Vedika";
        String name2="Vedika";
        if(name1==name2) System.out.println("both equal");
        else System.out.println("not equals");

        //using .equals();   (check content of two strings with case sensitivity

        String p ="Course";
        String q =  new String("Course");
        //String q = "Course";
        if(p.equals(q)) System.out.println("Both equals");
        else System.out.println("Not equals");


        //usiong .eualsIgnoreCase(); its check content & also ignire cases
        String x ="COURSE";
        String y = "CoUrsE";
        if(x.equalsIgnoreCase(y)) System.out.println("Equal strings");
        else System.out.println(" not Equal strings");

        //User Inputs
        //using next();
        System.out.println("Provide the value");
        String s = sc.next();
        System.out.println(s);
        sc.nextLine();
        //using nextLine();
        System.out.println("Provide the value");
        String se = sc.nextLine();
        System.out.println(se);

     




    }
}
