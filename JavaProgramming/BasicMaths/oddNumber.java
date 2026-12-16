package JavaProgramming.BasicMaths;
import java.util.Scanner;

//Count number of odd digits in a number
public class oddNumber {
    
    public static int countOddDigit(int n) {
        int count=0;
        while(n>0){
            int r=n%10;
            if(r%2==1){
                count+=1;
            }
            n=n/10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number: ");
        int n=sc.nextInt();
        int result=countOddDigit(n);
        System.out.println("Total Number of OddNumber in "+n+ " are: "+result);
    }
}
