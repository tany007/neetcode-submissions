class Solution {
    public int mySqrt(int x) {
        int sqt=0;
        int left = 0;
        int right = x;

        while(left <= right) {
            int mid = left + (right - left)/2;
            long square = (long) mid * mid;

            if(square == x)
                return mid;
            else if(square < x){
                sqt = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return sqt;
    }
}