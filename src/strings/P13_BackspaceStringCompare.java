package strings;

public class P13_BackspaceStringCompare {

    public static boolean exec(String s, String t){
        int i = s.length() - 1;
        int j = t.length() - 1;
        while(i >=0 || j >=0){
            i = getNextValidIndex(s,i);
            j= getNextValidIndex(t,j);
            if(i < 0 && j < 0) return true; // Edge case where the backspace removes all the left characters
            if(i < 0 || j < 0) return false; // Edge case where the backspace removes all left characters in one string alone.
            if(s.charAt(i) != t.charAt(j)) return false;
            i--;
            j--;
        }
        return true;
    }


    private static int getNextValidIndex(String str, int currentIndex){
        int skip = 0;
        while(currentIndex >= 0){
            if(str.charAt(currentIndex) == '#'){
                skip++;
                currentIndex--;
            }
            else if(skip > 0 && str.charAt(currentIndex) != '#'){
                skip--;
                currentIndex--;
            }
            else{
                break;
            }
        }
        return currentIndex;
    }
}
