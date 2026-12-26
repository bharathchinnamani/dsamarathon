package binarysearch;

public class P13_Bouqets {

    public static int exec(int[] nums, int m, int k){
        if(nums.length < m*k) return -1;
        int start = 1;
        int end = getMax(nums); // Going beyond this limit is pointless
        int result = -1;
        while(start <= end){
            int mid = start + (end - start)/2; // Here mid is the number of days for the flower to bloom
            if(isPossible(nums,m,k,mid)){
                result = result == -1 ? mid : Math.min(result,mid);
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        return result;
    }

    private static boolean isPossible(int[] nums,int m, int k, int dayCount){
        int kTracker = k;
        for(int day: nums){
            if(day <= dayCount){
                kTracker--;
            }else{
                kTracker = k;
            }
            if(kTracker == 0){
                m--;
                kTracker = k;
            }
            if(m == 0) return true;
        }
        return false;
    }


    private static int getMax(int[] nums){
        int result = nums[0];
        for(int data : nums)
            result = Math.max(result,data);
        return result;
    }

}
