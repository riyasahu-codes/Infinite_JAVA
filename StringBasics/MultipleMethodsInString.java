package StringBasics;

public class MultipleMethodsInString {
    public static void main(String[] args){

        // .length()
        String s = "Java";
        System.out.println(s.length());

        //.charAt(index)
        String st = "Java";
        System.out.println(st.charAt(3));   //3rd index character will be print(a)

        //.equals()
        String a = "Riya";
        String b = "Riya";
        System.out.println(a.equals(b));   //gives boleans value

        //.equalsignoreCase()
        String c = "riya";
        String d ="RIYA";
        System.out.println(c.equalsIgnoreCase(d));

        //.toUpperCase();
        String str = "riya";
        System.out.println(str.toUpperCase());

        //.toLowwerCase()
        String srt = "RIYa";
        System.out.println(srt.toLowerCase());

        //.isempty();
        // empty ---> length---->0
        String rst = "";
       // String rst = " ";   //here space ki length rhegi is false aayega
        System.out.println(rst.isEmpty());

        //.isBlank();
        //blank---->empty or Spaces
        String trs = "";
       // String trs = "   ";
        System.out.println(trs.isBlank());
        System.out.println(trs.length());

        //.subString();
        String Greet ="Hellow Riya Good Moring";
        System.out.println(Greet.substring(2,10));  //end index not printed

        //.contains();
        String name ="Java is Love";
       // System.out.println(name.contains("a"));
        System.out.println(name.contains("is"));

        //.trim();
        String tr ="  I Love   ";
        System.out.println("before triming: "+tr);
        System.out.println("before triming: "+tr.length());
          tr = tr.trim();
        System.out.println("After triming: "+tr);
        System.out.println("after triming: "+tr.length());

        //.startsWith();  casesensitive hota hai ye
        String sx = "Java is My Domain";
        System.out.println(sx.startsWith("Ja"));
        //System.out.println(sx.startsWith("JAV"));   false bcs case

        //.endsWith()
        String xs = "JAVA is My Domain";
        System.out.println(xs.endsWith("main"));
       // System.out.println(xs.endsWith("MAIN"));    false

        //.valueOf(any data)
        int num = 100;
        System.out.println(num+1);  //int concatenation 100+1=101
        String ss = String.valueOf(num);
        System.out.println(ss+1);
        //string convate (string+int)--->100+1=1001


        //.CharArray();
        String sas ="Ja va";
        char[]arr =sas.toCharArray(); //convert into single char

        //print array
        for(char ch:arr){
            System.out.println(ch);
        }

        //.replace(old char ,new char);
        String ssr ="Banana";
        System.out.println(ssr.replace("a","o"));

        String cource = "Java";
        System.out.println(cource.replace("Java","Pyhton"));

        String city = "I live in Bhopal";
        System.out.println(city.replace("Bhopal","Indore"));


        //.split()
        String sss = "Mango,Banana,Guawa,Apple";
        String[]brr = sss.split(",");
        for(String se:brr){
            System.out.println(se);



    }
}}
