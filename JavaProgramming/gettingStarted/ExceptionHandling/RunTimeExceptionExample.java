package JavaProgramming.gettingStarted.ExceptionHandling;

public class RunTimeExceptionExample {
    public static void main(String[] args) {
        int numerator=10;
        int denominator=0;

        try{
            int result=numerator/denominator; //this will caused arithmetic exception
            System.out.println("Result"+result );
        }catch(ArithmeticException e){
            System.out.println("Error: Cannot be divided by 0");
        }
    }
}
