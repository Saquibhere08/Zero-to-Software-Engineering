package JavaProgramming.searching;

//Given an array of integers nums and an integer target, find the smallest index (0 based indexing) where the target appears in the array. If the target is not found in the array, return -1
public class linearSearch {
    public static void main(String[] args) {
        int[]arr={1,6,7,8,9};
        System.out.println();
        int result=linearSearch(arr, 7);
        System.out.println("Index: "+result);
    }
    static int linearSearch(int[]arr,int target){
        if(arr==null){
                return -1;
            }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
