package strings;

import module java.base;

public class P12_StringCompression {

    public static int exec(char[] nums){
        int result = 0;
        int indexTracker = 0;
        char trackingChar = nums[0];
        int trackingCharCount = 1;
        for(int i=1;i<nums.length;i++){
            if(nums[i] == trackingChar){
                trackingCharCount++;
            }else{
                // Result update
                result++; nums[indexTracker++] = trackingChar;
                if(trackingCharCount != 1){
                    char[] trackingCharCountArray = String.valueOf(trackingCharCount).toCharArray();
                    for(char data : trackingCharCountArray){
                        nums[indexTracker++] = data;
                        result++;
                    }
                }
                // tracking char update
                trackingChar = nums[i];
                trackingCharCount = 1;
            }
        }
        // Result update
        result++; nums[indexTracker++] = trackingChar;
        if(trackingCharCount != 1){
            char[] trackingCharCountArray = String.valueOf(trackingCharCount).toCharArray();
            for(char data : trackingCharCountArray){
                nums[indexTracker++] = data;
                result++;
            }
        }
        return result;
    }
}
