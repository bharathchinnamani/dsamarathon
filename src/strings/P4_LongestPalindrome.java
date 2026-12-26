package strings;

public class P4_LongestPalindrome {

    public static String exec(String s){
        int startIndex = 0;
        int endIndex = 0;
        int resultLength = 0;
        for(int i=0;i<s.length();i++){
            int oddLength = getLength(s,i,i);
            int evenLength = getLength(s,i,i+1);
            int maxLength = Math.max(oddLength, evenLength);
            if(maxLength > resultLength){
                startIndex = i - (maxLength-1)/2;
                endIndex = i + (maxLength)/2;
                resultLength = maxLength;
            }
        }
        return s.substring(startIndex,endIndex+1);
    }


    private static int getLength(String s, int left,int right){
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return right - left -1;
    }
}
