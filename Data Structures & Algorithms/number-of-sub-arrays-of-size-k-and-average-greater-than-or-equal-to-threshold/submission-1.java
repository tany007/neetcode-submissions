class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        
         int n = arr.length;
        int l = 0, r = k - 1;
        int count = 0;
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }
        while (r < n) {
            if (sum / k >= threshold) {
                count++;
            }
            sum -= arr[l];
            l++;
            r++;
            if (r < n) {
                sum += arr[r];
            }
        }
        return count;
    }
}