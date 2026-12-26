package strings;

import module java.base;

public class P11_MaxVowels {

    public static int exec(String s, int k){
        int result = 0;
        int vowelCount = 0;

        // Looping through String s
        int left = 0;
        for(int right=0;right<s.length();right++){

            // Updating the vowel count variable
            char rightChar = s.charAt(right);
            if(isVowel(rightChar)){
                vowelCount++;
            }



            int currentWindowLength = right - left +1;
            // updating the left pointer and undoing the changes done by right pointer
            if(currentWindowLength > k){
                char leftChar = s.charAt(left);
                if(isVowel(leftChar)) vowelCount--;
                left++;
            }

            // Updating the result
            currentWindowLength = right - left +1;
            if(currentWindowLength == k){
                result = Math.max(result,vowelCount);
            }

        }
        return result;
    }


    private static boolean isVowel(char s){
        return s == 'a' || s == 'e' || s == 'i' || s == 'o' || s == 'u';
    }
}
