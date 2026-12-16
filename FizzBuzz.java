public class FizzBuzz{
    public static void main(String[] args){

        for(int count=1; count <= 100; count++){

            
            if(count % 5 ==0){
                System.out.println("Fizz");

            }
            if (count % 3==0){
                System.out.println("Buzz");

            }
            if (count % 5 ==0 && count % 3 ==0){
                System.out.println("FizzBuzz");
            }

            System.out.println(count);

        }

    }
}