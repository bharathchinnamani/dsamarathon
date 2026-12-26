package binarysearch;

public class P15_SmallestDivisor {


    public static int exec(int[] nums, int threshold){
        // Objective is to find the divisor so that the sum should be within the threshold
        int start = 1;
        int end = getMax(nums);
        int result = end; // This is the worst case scenario - Maximum number in an array
        while(start <= end){
            int mid = start + (end - start)/2; // Here mid is the divisor
            int sum = getSum(nums,mid);
            if(sum <= threshold){
                // Store the divisor and decrease the divisor for better value
                result = Math.min(result,mid);
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        return result;
    }


    private static int getSum(int[] nums, int divisor){
        int result = 0;
        for(int data : nums){
            result += (data % divisor == 0) ? (data/divisor) : (data/divisor)+1;
        }
        return result;
    }

    private static int getMax(int[] nums){
        int result = nums[0];
        for(int data : nums)
            result = Math.max(result,data);
        return result;
    }


}
