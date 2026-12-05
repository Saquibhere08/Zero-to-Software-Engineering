package Java.arrays;

import java.util.Arrays;

public class countOddNumbers {
    // Count of odd numbers in Array
    // Given an array of n elements. The task is to return the count of the number of odd numbers in the array.

    public static void main(String[] args) {
    
        int[]arr={2,3,45,6,7,8,39};
        int result=countOdd(arr);
        System.out.println("Array: "+Arrays.toString(arr));
        System.out.println("Number of Odd Numbers in array: "+result);
    }

    static int countOdd(int []arr){
        int count=0;
        int n=0;
        while(n<=arr.length-1){
            if(arr[n]%2!=0){
                count++;
            }
            n++;
        }


        return count;
    }


}
