class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        int l = 0, r = k - 1;
        int result = Integer.MAX_VALUE;
        
        while(r < n) {
            result = Math.min(result, nums[r] - nums[l]);
            l++;
            r++;
        }
        return result;
    }
}