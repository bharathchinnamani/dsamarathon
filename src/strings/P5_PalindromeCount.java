package strings;

public class P5_PalindromeCount {

    public static int exec(String s){
        int result = 0;
        for(int i=0;i<s.length();i++){
            int oddCount = getPalindromeCount(s,i,i);
            int evenCount = getPalindromeCount(s,i,i+1);
            result += oddCount; result+= evenCount;
        }
        return result;
    }

    private static int getPalindromeCount(String s, int left, int right){
        int count = 0;
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;right++;
            count++;
        }
        return count;
    }
}
