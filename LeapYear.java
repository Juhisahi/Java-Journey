import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        //if (year % 4 == 0){
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " is a leap year");
        }
        else {
            System.out.println(year + " is not a leap year");
        }
        //A year is a leap year if it is divisible by 400, or if it is divisible by 4 but not by 100; we check 100 to exclude century years like 1900 and 400 to include century years like 2000.
    }
}
