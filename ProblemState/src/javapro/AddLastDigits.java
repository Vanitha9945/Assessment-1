package javapro;

public class AddLastDigits {

    // Method to add last digits of two numbers
    public static int addLastDigits(int input1, int input2) {
        // Take absolute values to ignore sign
        input1 = Math.abs(input1);
        input2 = Math.abs(input2);

        // Extract last digit using % 10
        int lastDigit1 = input1 % 10;
        int lastDigit2 = input2 % 10;

        // Return their sum
        return lastDigit1 + lastDigit2;
    }

    // Main method to test the function
    public static void main(String[] args) {
        // Sample test cases
        int result1 = addLastDigits(267, 154);      // 7 + 4 = 11
        int result2 = addLastDigits(267, -154);     // 7 + 4 = 11
        int result3 = addLastDigits(-267, 154);     // 7 + 4 = 11
        int result4 = addLastDigits(-267, -154);    // 7 + 4 = 11
        int result5 = addLastDigits(100, 200);      // 0 + 0 = 0

        // Display results
        System.out.println("Sum of last digits (267, 154): " + result1);
        System.out.println("Sum of last digits (267, -154): " + result2);
        System.out.println("Sum of last digits (-267, 154): " + result3);
        System.out.println("Sum of last digits (-267, -154): " + result4);
        System.out.println("Sum of last digits (100, 200): " + result5);
    }
}