package JavaProgramming.BasicMaths;

import java.util.Scanner;

public class palindromeNumber {
    static boolean isPalindrome(int n) {
        int original=n;
        long reverse=0;

        if(n<0){
            return false;
        }

        while(n>0){
            int r=n%10;
            reverse=reverse*10+r;
            n=n/10;
        }
        return original==reverse;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n=sc.nextInt();
        boolean result=isPalindrome(n);
        System.out.println(n+" is Palindrome Number? "+result);
    }
}
