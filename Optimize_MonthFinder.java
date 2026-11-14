import java.util.Scanner;

public class Optimize_MonthFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] months = {
                "January", "February", "March", "April", "May",
                "June", "July", "August", "September", "October",
                "November", "December"
        };
        System.out.println("Enter the month number (1-12): ");
        int monthNum = sc.nextInt();

        if (monthNum >= 1 && monthNum <= 12) {
            System.out.println(months[monthNum - 1]); //in java array indexing stats from 0 not 1
            //suppose the user enters 8 , we want August
            //but August is stored at index 7 not 8 because of the java array storage rules
        } else {
            System.out.println("Invalid month number!");
        }
    }
}
