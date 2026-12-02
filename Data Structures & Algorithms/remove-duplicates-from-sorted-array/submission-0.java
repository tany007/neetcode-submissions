class Solution {
    public int removeDuplicates(int[] nums) {

        int len = nums.length;

        for(int i=0;i<len;i++) {
            for(int j=i+1;j<len;j++){
                if(nums[i]==nums[j]) {
                    for(int k=j;k<len-1;k++){
                        nums[k] = nums[k+1];
                    }
                    len--;
                    j--;
                }
            }
        }
        return len;
    }
}