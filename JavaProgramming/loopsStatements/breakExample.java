package JavaProgramming.loopsStatements;

public class breakExample{
    public static void main(String[] args) {
        int[]numbers={1,3,5,7,9,2,4};
        for(int num:numbers){
            if(num>5){
                System.out.println("First number is greater than 5: "+num);
                break;
            }
        }
    }
}
