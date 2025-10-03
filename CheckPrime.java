import java.util.Scanner;

public class CheckPrime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        boolean result = isPrime(number);
        if (result) {
            System.out.println(number  + " is Prime Number");
        }
        else{
            System.out.println(number  + " is not Prime Number");
        }
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false; // numbers <= 1 are not prime
        }
        // check divisibility from 2 up to n-1
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false; // found a divisor
            }
        }
        return true; // no divisors found, it's prime
    }


}
