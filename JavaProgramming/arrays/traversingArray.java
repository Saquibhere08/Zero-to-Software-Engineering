package JavaProgramming.arrays;

import java.util.Arrays;

public class traversingArray {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6,7};
        traverse(arr);
    }
    //traversing function
    public static void traverse(int []arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println(Arrays.toString(arr));
    }
}
