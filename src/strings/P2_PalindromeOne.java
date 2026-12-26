package strings;

public class P2_PalindromeOne {

    public static boolean exec(String s){
        int left = 0;
        int right = s.length() -1;
        while(left < right){
            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));
            boolean isLeftValid = Character.isLetterOrDigit(leftChar);
            boolean isRightValid = Character.isLetterOrDigit(rightChar);
            if(isLeftValid && isRightValid){
                if(leftChar == rightChar){
                    left++;
                    right--;
                    continue;
                }else{
                    return false;
                }
            }
            if(!isLeftValid){
                left++;
            }
            if(!isRightValid){
                right--;
            }
        }
        return true;
    }
}
