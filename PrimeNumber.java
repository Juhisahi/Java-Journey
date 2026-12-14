import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        //Approach 1: Check Divisibility from 1 to n
//        int count = 0;
//        for (int i = 1; i <= num; i++) {
//            if (num % i == 0) {
//                count = count + 1;
//            }
//        }

        // Approach 2: Checks Divisibility from 2 to n - 1
//        boolean isPrime = num > 1;
//        for (int i = 2; i < num && isPrime; i++) {
//            if (num % i == 0) {
//                isPrime = false;
//                break;
//            }
//        }
        //Approach 3: Check Divisibility from 2 to √n
        boolean isPrime = true;
        if (num <= 1) {
            isPrime = false;
        }
        else {
            for(int i = 2; i <= num / i; i++) { //or for (int i = 2; i <= Maath.sqrt(num); i++)
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        //---
            if (isPrime) {  // if (count == 2) for approach 1
                System.out.print(num + " is a prime number");
            } else {
                System.out.print(num + " is not a prime number");
            }


    }
}
