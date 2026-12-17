import java.util.Scanner;
    public class BMICalculator{
        public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);


            System.out.print("Enter your weight in kilograms: ");
            double weight = scanner.nextDouble();

            System.out.print("Enter your height in meters: ");
            double height = scanner.nextDouble();
            
         
            double bmi = calculateBMI(weight, height);

            displayBMIResult(bmi);

        }

            public static double calculateBMI(double weight, double height){

                   double bmi = weight / (height * height);

                return bmi;
            }

            public static void displayBMIResult(double bmi){

                System.out.printf("Your BMI is: %.2f%n", bmi);
            
            if(bmi < 18.5){
                System.out.println("You are underweight.");
            } else if(bmi >= 18.5 && bmi < 24.9){
                System.out.println("You have a normal weight.");x
            } else if(bmi >= 25 && bmi < 29.9){
                System.out.println("You are overweight.");
            } else {
                System.out.println("You are obese.");
            }
            
            
        }

}