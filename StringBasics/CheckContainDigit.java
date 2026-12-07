package StringBasics;

public class CheckContainDigit {
    static void main(String[] args) {
     String st = "1234abcd3";
     boolean isDigit = true;
     for(int i=0;i<st.length();i++){
         char ch = st.charAt(i);
         if(ch>='0'&&ch<='9'){
             isDigit = true;
         }
         else{
            isDigit = false;
            break;
         }
     }
     if(isDigit==true) System.out.println("only digit contains");
     else System.out.println("no");
}}
