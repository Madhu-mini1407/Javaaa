import java.util.Scanner;

public class index {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int number = input.nextInt();
        
        int originalNumber = number;
        String reversedDigits = "";

        while (number > 0) {
            int digit = number % 10; 
            reversedDigits += digit; 
            number = number / 10; 
        }

        System.out.println("The reverse of " + originalNumber + " is: " + reversedDigits);
        
    }
}
