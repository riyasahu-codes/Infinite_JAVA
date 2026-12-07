package StringBasics;

public class PrintChar {
    public static void main(String[] args) {
        String sc = "Java";
        printString(sc);
        //optimal way to print
        for (int i = 0; i < sc.length(); i++) {
            System.out.println(sc.charAt(i));
        }
        //normal not that much optimal
        char[] arr = sc.toCharArray();
        for (char ch : arr) {
            System.out.println(ch);
        }
    }


    //by method call
    static void printString(String sc) {
        for (int i = 0; i < sc.length(); i++) {
            System.out.println(sc.charAt(i));
        }
    }
}