import java.util.Scanner;
public class IntergersMultiple {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int firstNumber = input.nextInt();
        System.out.print("Enter Second Number: ");
        int secondNumber = input.nextInt();
        if (firstNumber % secondNumber == 0) {
            System.out.printf("%d is a multiple of %d%n", firstNumber, secondNumber);
        } else {
            System.out.printf("%d is not a multiple of %d%n", firstNumber, secondNumber);
        }
    }
}