package JavaProgramming.arrays;

public class reverseArray {
    //reverse an array
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5};

    }
    static void reverse(int[]arr){
        int n=arr.length;
        int temp[];
        for (int i = 0; i < arr.length; i++) {
            temp[n-i-1]=arr[i];
        }

    }
}
