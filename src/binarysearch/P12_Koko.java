package binarysearch;

public class P12_Koko {

    public static int exec(int[] piles,int h){
        int start = 1;
        int end = getMax(piles); // Going beyond this speed is pointless
        int result = end;
        while(start <= end){
            int mid = start + (end - start)/2; // Mid is the speed
            long time = getTime(piles,mid);
            if(time <= h){
                // Store the speed and Decrease the speed further so that koko can eat slowly
                result = Math.min(result,mid);
                end = mid -1;
            }else{
                // Increase the speed to complete all the piles
                start = mid +1;
            }
        }
        return result;
    }

    private static long getTime(int[] piles, int speed){
        long result = 0;
        for(int data : piles){
            result += (data % speed == 0) ? data/speed : (data/speed) + 1;
        }
        return result;
    }

    private static int getMax(int[] nums){
        int result = nums[0];
        for(int data : nums)
            result = Math.max(data, result);
        return result;
    }
}
