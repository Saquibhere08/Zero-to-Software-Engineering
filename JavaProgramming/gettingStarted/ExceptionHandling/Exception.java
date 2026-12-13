package JavaProgramming.gettingStarted.ExceptionHandling;

public class Exception {
    public static void main(String[] args) {
        int numerator=10;
        int denominator=0;

        try{
            //code that may throw an exception
            int result=numerator/denominator; //this code will throw an exception
            System.out.println("Result: "+result);
        }
        catch(ArithmeticException e){
            //code to handle that exception
            System.out.println("Error: Cannot divide by 0");
        }finally{
            System.out.println("This Block of code will execute regardless of an Exception");
        }
    }
}
