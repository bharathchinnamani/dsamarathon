package binarysearch;

public class P14_CapacityShip {

    public static int exec(int[] nums,int days){
        int start = getMax(nums);
        int end = getSum(nums);
        int result = end;
        while(start <= end){
            int mid = start + (end - start)/2; // mid is the capacity of the ship
            if(isPossible(nums,days,mid)){
                result = Math.min(result,mid);
                end = mid -1;
            }else{
                start = mid +1;
            }
        }
        return result;
    }

    private static boolean isPossible(int[] nums,int days, int capacity){
        int track = 0;
        for(int data : nums){
            if(track + data > capacity){
                days--;
                track = data;
            }else{
                track+=data;
            }
        }
        // Flushing the final track
        if(track > 0) days--;
        return days >= 0;
    }

    private static int getMax(int[] nums){
        int result = nums[0];
        for(int data : nums)
            result = Math.max(data,result);
        return result;
    }

    private static int getSum(int[] nums){
        int result = 0;
        for(int data : nums)
            result+= data;
        return result;
    }
}
