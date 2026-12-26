package strings;

import module java.base;

public class P8_Permutation {

    public static boolean exec(String s1, String s2){

        // Early Returns
        if(s1.length() > s2.length()) return false;

        // Creation of trackMap
        var trackMap = new HashMap<Character,Integer>();
        for(char data : s1.toCharArray()){
            int value = trackMap.containsKey(data) ? trackMap.get(data) + 1 : 1;
            trackMap.put(data,value);
        }

        // Creation of count variable for tracking
        int count = s1.length();

        // Looping through s2
        int left = 0;
        for(int right=0;right < s2.length();right++){
            char rightChar = s2.charAt(right);

            // updating the trackMap
            if(trackMap.containsKey(rightChar)){
                if(trackMap.get(rightChar) > 0) count--;
                trackMap.put(rightChar,trackMap.get(rightChar)-1);
            }


            int currentWindowLength = right - left +1;
            // Left pointer and undoing the changes done by right pointer
            if(currentWindowLength > s1.length()){
                char leftChar = s2.charAt(left);
                if(trackMap.containsKey(leftChar)){
                    if(trackMap.get(leftChar) >= 0) count++;
                    trackMap.put(leftChar,trackMap.get(leftChar)+1);
                }
                left++;
            }

            // Updating the result
            if(count == 0)
                return true;


        }
        return false;

    }
}
