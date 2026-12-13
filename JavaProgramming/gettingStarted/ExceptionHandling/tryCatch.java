package JavaProgramming.gettingStarted.ExceptionHandling;
public class tryCatch {
    public static void main(String[] args) {
        int[]numbers={1,2,3,4};
        int index=5;

        try{
            //trying to access the invalid index
            System.out.println("Number: "+numbers[index]);
            //trying to divide it by 0
            int result=10/0;
            System.out.println("result: "+result);

        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Error: Index out of Bounds");
        }catch(ArithmeticException e){
            System.out.println("Error: Cannot divide by 0");
        }
    }
}
