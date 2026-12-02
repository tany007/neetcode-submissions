class Solution {
    public int findMin(int[] nums) {
        int len = nums.length;
        int l = 0;
        int r = len - 1;
        int mid = 0;
        int ans = nums[0];

        if(nums.length==1){
            return nums[0];
        }

        while(l <= r){
            if(nums[l] < nums[r]){
                ans = Math.min(ans, nums[l]);
            }
            mid = (l + r)/2;
            ans = Math.min(ans, nums[mid]);

            if(nums[l] <= nums[mid]){
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }
        return ans;
    }
}
