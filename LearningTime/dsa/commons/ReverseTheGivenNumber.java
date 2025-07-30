public class ReverseTheGivenNumber {
    public static void main(String[] args) {
        int n = 10899;
        int rev = 0;
        while (n>0) { //the loop should run until n is greater than 0
            int lastDigit = n%10; //getting the remainder in the lastDigit variable.
            rev = (rev * 10)+lastDigit; //this is how we are supposed to play with unit places.
            n/=10; //going to next digit after the last digit and so on.
        }
        System.out.println(rev); //output check time.
    }
}
