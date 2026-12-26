package strings;

import module java.base;

public class P6_Anagram {

    public static List<Integer> exec(String s, String p){

        // Creation of result variable
        var result = new LinkedList<Integer>();

        // Tracker map and variable creation
        var pMap = new HashMap<Character,Integer>();
        int count = p.length();
        for(char data : p.toCharArray()){
            int value = pMap.containsKey(data) ? pMap.get(data) +1 : 1 ;
            pMap.put(data,value);
        }

        // Looping through s with the window to find the anagrams start Index
        int left = 0;
        for(int right = 0;right < s.length();right++){

            // Updating the pMap with the right pointer
            char rightChar = s.charAt(right);
            if(pMap.containsKey(rightChar)){
                if(pMap.get(rightChar) > 0) count--;
                pMap.put(rightChar,pMap.get(rightChar) -1);
            }

            // Updating the left pointer once we cross the window length
            int currentWindowLength = right - left +1;
            if(currentWindowLength > p.length()){
                char leftChar = s.charAt(left);
                if(pMap.containsKey(leftChar)){
                    if(pMap.get(leftChar) >= 0) count++;
                    pMap.put(leftChar, pMap.get(leftChar) +1);
                }
                left++;
            }

            // Updating the result once the count reaches zero
            if(count == 0) result.add(left);
        }
        return result;
    }
}
