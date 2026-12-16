import java.util.Scanner;
	public class DiscountCalculator{
		public static void main(String[] args){
	
			Scanner input = new Scanner(System.in);
			
			System.out.print("Enter the Original Price: ");
			double originalPrice = input.nextDouble();
			
			System.out.print("Enter the Discounted Percentage: ");
			double discountPercentage = input.nextDouble();
			
			double discountAmount = (discountPercentage / 100) * originalPrice;
			double fairPrice = originalPrice - discountAmount;
			
		System.out.printf("The discount amount is: %.2f%n", discountAmount);
        System.out.printf("The final price after discount is: %.2f%n", fairPrice);
			
			
		}
	}