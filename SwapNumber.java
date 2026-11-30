public class SwapNumber {
    public static void main(String[] args) {

        int num1 = 10;
        int num2 = 20;

        // Swaping done by using a 3rd variable
//        System.out.println("Before swapping: num1 = " + num1 + ", num2 = " + num2);
//        int temp = num1;
//        num1 = num2;
//        num2 = temp;
//        System.out.println("After swapping: num1 = " + num1 + ", num2 = " + num2);

        // Swaping done WITHOUT using a 3rd variable
        // Addition and Subtraction Approach
//        System.out.println("Before swapping: num1 = " + num1 + ", num2 = " + num2);
//        num1 = num1 + num2;
//        num2 = num1 - num2;
//        num1 = num1 - num2;
//        System.out.println("After swapping: num1 = " + num1 + ", num2 = " + num2);

        // XOR Approach
        System.out.println("Before swapping: num1 = " + num1 + ", num2 = " + num2);
        num1 = num1 ^ num2;
        num2 = num1 ^ num2;
        num1 = num1 ^ num2;
        System.out.println("After swapping: num1 = " + num1 + ", num2 = " + num2);
    }
}
