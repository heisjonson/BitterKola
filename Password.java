import java.util.Scanner;
    public class Password{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);

            System.out.print("Enter Your Password: ");
            
            if (input.hasNextInt()) {
                int passWord = input.nextInt();
              enterPassword(passWord);
            } else {
                System.out.println("Invalid input. Please enter a numeric password.");
            }


        }
        public static int enterPassword(int passWord){
            int password =0;
            if(passWord > 1000 && password < 9999){
                System.out.println("Password Accepted");
            }else{
                System.out.println("Password Denied");
            }
            return password;
        }
    }