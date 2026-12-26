package binarysearch;

public class P3_InsertPos {

    public static int exec(int[] nums, int target){
        int start = 0;
        int end = nums.length -1;
        int result = nums.length;
        while(start <= end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] < target) start = mid +1;
            else{
                result = Math.min(result,mid);
                end = mid -1;
            }
        }
        return result;
    }

}
