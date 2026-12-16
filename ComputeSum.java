import java.util.Scanner;
    public class ComputeSum{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
           
            System.out.print("Enter Five Numbers: ");
            int number = input.nextInt();

            int firstDigit = number / 10000;
            int lastDigit = number % 10;
            int sum = firstDigit + lastDigit;

            System.out.printf("The sum of the first and ljavaast digits is: %d%n", sum);
        }
    }