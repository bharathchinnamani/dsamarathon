package strings;

import module java.base;

public class P14_LongestKUnique {

    public static int exec(String s, int k){
        int result = -1;
        var trackMap = new LinkedHashMap<Character,Integer>();
        int left = 0;

        // Looping through s
        for(int right=0;right<s.length();right++){

            // Updating the trackMap based on the order
            char rightChar = s.charAt(right);
            trackMap.remove(rightChar);
            trackMap.put(rightChar,right);

            // Updating the result
            if(trackMap.size() == k){
                int currentLength = right - left +1;
                result = result == -1 ? currentLength : Math.max(result,currentLength);
            }

            // Updating the left pointer
            if(trackMap.size() > k){
                left = trackMap.firstEntry().getValue() +1;
                trackMap.remove(trackMap.firstEntry().getKey());
            }
        }
        return result;
    }
}
