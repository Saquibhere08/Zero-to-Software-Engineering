package JavaProgramming.arrays;

import java.util.Arrays;

public class sumOfArrayElements {
    public static void main(String[] args) {
        int[]arr={10,20,30,40,50};
        int res=sumOfArray(arr);
        System.out.println("Array: "+Arrays.toString(arr));
        System.out.println("Sum of Array: "+res);

    }
    public static int sumOfArray(int[]arr){
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum=sum+arr[i];
        }
        return sum;
    }
}
