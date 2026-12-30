class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {

        int i=0,j=0,product=1,count=0;

        if(k<=1) {
            return 0;
        }

        for(j=0;j<nums.length;j++) {
            product *= nums[j];
            while(product >= k && i <= j) {
                product /= nums[i];
                i++;
            }
            count += j - i + 1;
        }
        return count;
    }
}