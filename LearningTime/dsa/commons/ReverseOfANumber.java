import java.util.Scanner;

public class ReverseOfANumber {
    public static void main(String[] args) {
        int n = 123456;
        Scanner sc =  new Scanner(System.in);
        //n = sc.nextInt();
       // int result;
        while (n>0) {
         int result = n%10;
            System.out.println(result);
          //  n = n/10;
            n/=10;
        }
        System.out.println("");

    }
}
