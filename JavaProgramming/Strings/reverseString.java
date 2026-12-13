package JavaProgramming.Strings;

import java.util.Arrays;

public class reverseString {
    public static void main(String[] args) {
        String[] s = {"h", "e", "l", "l", "o"};
        System.out.println("Before: " + Arrays.toString(s));
        rev(s);
        System.out.println("After:  " + Arrays.toString(s)); 
    }

    static void rev(String[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            String temp = s[left]; //using two-pointers //using a temp variable
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}