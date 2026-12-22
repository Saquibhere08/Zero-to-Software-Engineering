package JavaProgramming.BasicMaths;

import java.util.Scanner;

public class factorialNumber {
    static int findFac(int n){
        int ans=1;
        for (int i = 1; i <= n; i++) {
            ans=ans*i;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter n: ");
        int n=sc.nextInt();
        System.out.println("Factorial of "+n+ " is: "+findFac(n));
    }
}
