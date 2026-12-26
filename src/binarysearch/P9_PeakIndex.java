package binarysearch;

public class P9_PeakIndex {

    public static int exec(int[] nums){
        int start = 0;
        int end = nums.length -1;
        int finalIndex = nums.length -1;
        while(start <= end){
            int mid = start + (end - start)/2;
            if(mid+1 <= finalIndex && mid-1 >= 0 && nums[mid] > nums[mid+1] && nums[mid] > nums[mid-1]){
                return mid;
            }
            // First Half
            else if(mid == 0 && nums[mid] < nums[mid+1]){
                start = mid +1;
            }
            else if(nums[mid] > nums[mid-1]){
                start = mid +1;
            }
            // Second Half
            else if(mid == finalIndex && nums[mid] < nums[mid-1]){
                end = mid -1;
            }
            else if(nums[mid] > nums[mid+1]){
                end = mid -1;
            }
        }
        return -1;
    }
}
