package StringBasics;

import java.sql.SQLOutput;

public class BasicsOfString {
    public static void main(String[] args){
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



    }
}
