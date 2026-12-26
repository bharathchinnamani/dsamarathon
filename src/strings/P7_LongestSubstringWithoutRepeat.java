package strings;

import module java.base;

public class P7_LongestSubstringWithoutRepeat {

    public static int exec(String s){

        // Storing the index in the value of the map
        var trackMap = new HashMap<Character,Integer>();

        // Creating the result variable and left pointer
        int resultLength = 0;
        int left = 0;

        // Looping through the string
        for(int right=0;right<s.length();right++){
            char rightChar = s.charAt(right);
            if(trackMap.containsKey(rightChar)){
                int rightCharIndex = trackMap.get(rightChar);
                for(int i=left;i<=rightCharIndex;i++){
                    char iChar = s.charAt(i);
                    trackMap.remove(iChar);
                }
                // Left Pointer needs to be moved to that characters index +1  once we find the duplicate
                left = rightCharIndex + 1;
            }
            trackMap.put(rightChar,right);

            int currentWindowLength = right - left +1;
            resultLength = Math.max(currentWindowLength,resultLength);
        }
        return resultLength;
    }
}
