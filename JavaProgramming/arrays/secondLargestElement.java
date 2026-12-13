package JavaProgramming.arrays;

import java.util.Arrays;

public class secondLargestElement {
    static int secondLargest(int[] nums) {
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
           
            if(nums[i]>largest){
                secondLargest=largest;
                largest=nums[i];                
            }
            else if (nums[i] > secondLargest && nums[i] != largest) {
        secondLargest = nums[i];
    }    
    }
     if(secondLargest==Integer.MIN_VALUE){
        return -1;
    }
    return secondLargest;
   
}
public static void main(String[] args) {
    int[]nums={5,98,76,2,0};
    int result=secondLargest(nums);
    System.out.println("Array: "+Arrays.toString(nums));
    System.out.println("Second Largest Element: "+result);

}

}
