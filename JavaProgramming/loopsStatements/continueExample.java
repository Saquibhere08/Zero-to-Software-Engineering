package JavaProgramming.loopsStatements;

public class continueExample {
    public static void main(String[] args) {
        //used to skip the current iteration of a loop and move to the next
        //usefull to skip certain situations
        for (int i = 0; i < 10; i++) {
            if(i==5){
                continue; //skip the rest of this iterations
            }
            System.out.println(i);
        }
    }
}
