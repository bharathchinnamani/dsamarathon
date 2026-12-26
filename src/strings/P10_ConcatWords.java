package strings;

import module java.base;

public class P10_ConcatWords {

    public static List<Integer> exec(String s, String[] words){
        // Creation of result variable
        var result = new ArrayList<Integer>();

        // Creation of track map and variables
        int wordLength = words[0].length();
        int totalWordsLength = wordLength * words.length;
        var trackMap = new HashMap<String, Integer>();
        for(String data : words){
            int value = trackMap.containsKey(data) ? trackMap.get(data) +1 : 1;
            trackMap.put(data,value);
        }

        // Looping based on the offset
        for(int offset=0;offset<wordLength;offset++){

            // Looping through the string based on wordlength as window starting from different offsets.
            int left = offset;
            var windowMap = new HashMap<>(trackMap);
            int count = words.length;
            for(int right=offset;right + wordLength <= s.length();right+=wordLength){

                // Updating the map based on right pointer - Expanding
                String rightStr = s.substring(right,right+wordLength);
                if(windowMap.containsKey(rightStr)){
                    if(windowMap.get(rightStr) > 0) count--;
                    windowMap.put(rightStr,windowMap.get(rightStr)-1);
                }else{
                    // Resetting the window
                    windowMap.clear();
                    windowMap.putAll(trackMap);
                    count = words.length;
                    left=right+wordLength;
                }

                // Shrinking - Based on left pointer - Undoing the changes done by right pointer
                int currentWindowLength = right - left + wordLength;
                if(currentWindowLength > totalWordsLength){
                    String leftStr = s.substring(left,left+wordLength);
                    if(windowMap.containsKey(leftStr)){
                        if(windowMap.get(leftStr) >= 0) count++;
                        windowMap.put(leftStr,windowMap.get(leftStr)+1);
                    }
                    left+= wordLength;
                }

                // Updating the result
                if(count == 0) result.add(left);
            }
        }
        return result;
    }
}
