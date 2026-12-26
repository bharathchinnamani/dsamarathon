package binarysearch;

public class P11_Sqrt {

    public static int exec(int x){
        if(x == 0) return 0;
        if(x == 1) return 1;
        int start = 1;
        int end = x;
        int result = 1;
        while(start <= end){
            int mid = start + (end-start)/2;
            long value = (long)(mid) * mid;
            if(value == x){
                result = mid; break;
            }else if(value < x){
                result = Math.max(result,mid);
                start = mid +1;
            }else{
                end = mid -1;
            }
        }
        return result;
    }
}
