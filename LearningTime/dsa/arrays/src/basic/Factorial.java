public class Factorial {
    public static void main(String[] args) {
        System.out.println(Factorial.recursiveFactorial(0));
    }

    public static int recursiveFactorial(int num) {
        if(num==0) {
            return 1;
        }
        else {
            return (num*recursiveFactorial(num-1));
        }
    }
    public static long factorial(long num) {
        long result = 1;
        for (long i=1; i<=num; i++) {
            result = result*i;
        }
        return result;
    }
}
