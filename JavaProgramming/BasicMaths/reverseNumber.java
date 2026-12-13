package JavaProgramming.BasicMaths;

import java.util.Scanner;

public class reverseNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number: ");
        int num=sc.nextInt();

        int res=reverseNum(num);
        System.out.println("Reversed Number: "+res);
    }
    public static int reverseNum(int num){
        int revNum=0;
        while(num>0){
            int lastDigit=num%10;
            revNum=(revNum*10)+lastDigit;
            num=num/10;
        }
        return revNum;
    }
}
