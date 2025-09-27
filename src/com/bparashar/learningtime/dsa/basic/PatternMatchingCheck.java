package com.bparashar.learningtime.dsa.basic;

public class PatternMatchingCheck {
    public static void main(String[] args) {
        Object obj = get();
        if(obj instanceof String) {
            String str = (String) obj;
            System.out.println(str);
        }

        String str = "Myself - Bhuvan Parashar";
       // System.out.println(str.charAt(7));
       // System.out.println(str.charAt(16));
        for(int i=0; i<str.length(); i++){
            char c = str.charAt(i);
            if(c != ' ')
            {
                System.out.println(c);
            }
            else
            System.out.println();
        }
        printText(str);
    }
    public static void printText(String...args) {
        for(String t : args) {
            System.out.println(t);
        }
    }
    public static Object get() {
       return "Pattern matching in action";
        //return -1;
    }

}
