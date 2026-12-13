package JavaProgramming.arrays;

import java.util.Arrays;

public class checkArraySorted {
    // Check if the Array is Sorted I
    // Given an array arr of size n, the task is to check if the given array is sorted in (ascending / Increasing / Non-decreasing) order. If the array is sorted then return True, else return False.
    public static void main(String[] args) {
        int[]arr={6,5,4,3,2};
        System.out.println("Array: "+Arrays.toString(arr));
        boolean res=arraySortedOrNot(arr);
        System.out.println("Sorted or Not?: "+res);
    }
    static boolean arraySortedOrNot(int[] arr) {
       for(int i=1;i<arr.length;i++){
        if(arr[i]<arr[i-1]){
            return false;
        }
        
       }
       return false;
}
}
