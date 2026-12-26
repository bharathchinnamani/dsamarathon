package strings;

import module java.base;

public class P9_MinimumWindow {

    public static String exec(String s, String t){

        // Early Return validations
        if(t.length() > s.length()) return "";

        // tMap Creation
        var tMap = new HashMap<Character,Integer>();
        for(char data : t.toCharArray()){
            int value = tMap.containsKey(data) ? tMap.get(data) +1 : 1;
            tMap.put(data, value);
        }

        // count and left pointer creation
        int count = t.length(); int left = 0;

        // result variables creation
        int startIndex = 0;int resultLength = Integer.MAX_VALUE;


        for(int right = 0;right < s.length();right++){
            char rightChar = s.charAt(right);
            if(tMap.containsKey(rightChar)){
                if(tMap.get(rightChar) > 0) count--;
                tMap.put(rightChar,tMap.get(rightChar)-1);
            }

            while(count == 0){
                // Result variable update
                int currentWindowLength = right - left +1;
                if(currentWindowLength < resultLength){
                    resultLength = currentWindowLength;
                    startIndex = left;
                }

                // undoing the changes done by right pointer
                char leftChar = s.charAt(left);
                if(tMap.containsKey(leftChar)){
                    if(tMap.get(leftChar) == 0) count++;
                    tMap.put(leftChar,tMap.get(leftChar)+1);
                }

                // Incrementing the left pointer
                left++;
            }
        }

        return resultLength == Integer.MAX_VALUE ? "" : s.substring(startIndex,startIndex+resultLength);


    }
}
