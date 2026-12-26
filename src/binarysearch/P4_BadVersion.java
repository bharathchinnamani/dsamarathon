package binarysearch;

public class P4_BadVersion {

    private static boolean isBadVersion(int num){
        return true;
    }

    public static int exec(int x){
        int start = 1;
        int end = x;
        int result = x;
        while(start <= end){
            int mid = start + (end - start)/2;
            if(isBadVersion(mid)){
                result = Math.min(result,mid);
                end = mid-1;
            }else{
                start = mid +1;
            }
        }
        return result;
    }
}
