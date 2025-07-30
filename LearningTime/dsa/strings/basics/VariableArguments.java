public class Main {
    public static void main(String... args) {
        System.out.println("Hello world again!");
        String[] splitstrings = "Hello world again".split(" ");
        printText(splitstrings);
        System.out.println(">".repeat(10));
        printText("Hello");
        System.out.println(">".repeat(10));
        printText("Hello World Again");
        System.out.println(">".repeat(10));
        printText();
        //thus the printText method is an overloaded method and it can even accept no parameter. 
    }

    private static void printText(String... textList){
        for (String t : textList){
            System.out.println(t);
        }
    }
}