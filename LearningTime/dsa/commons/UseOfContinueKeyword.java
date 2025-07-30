import java.util.Scanner;

public class UseOfContinueKeyword {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        //n = sc.nextInt();
//        for(int i=0; i<=10; i++) {
//            if (i==3) {
//                continue;
//            }
//            System.out.println(i);

        do {
            System.out.println("Enter your number: ");
            int n = sc.nextInt();
            if (n%10==0) {
                continue;
            }
            System.out.println("Number was: " +n);
        }while (true);
    }
}
