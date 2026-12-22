package JavaProgramming.BasicMaths;

import java.util.Scanner;

public class armstrongNumber {
    /*
    An armstrong number is a number which is equal to the sum of the digits of the number,
    raised to the power of the number of digits.
    Example 1:
    Input: n = 153
    Output: true
    Explanation: Number of digits : 3.
    13 + 53 + 33 = 1 + 125 + 27 = 153.
    Therefore, it is an Armstrong number.
    */

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N: ");
        int num=sc.nextInt();
        System.out.println("is "+num+" a Armstrong Number?");
        System.out.println(isArmstrong(num));
    }
    static boolean isArmstrong(int num){
        int sum=0;
        int temp=num;
        int count=(int)Math.log10(num)+1;
        while(num>0){
            int largestDigit=num%10;
            sum += Math.round(Math.pow(largestDigit, count));
            num=num/10;
        }
        return (temp==sum);
    }
}
