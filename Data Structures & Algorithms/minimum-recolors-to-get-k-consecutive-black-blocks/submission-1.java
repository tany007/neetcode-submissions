class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n = blocks.length();
        int minRecolors = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;
        int countW = 0;

        while (right < n) {
            if (blocks.charAt(right) == 'W') {
                countW++;
            }

            if (right - left + 1 == k) {
                minRecolors = Math.min(minRecolors, countW);
                if (blocks.charAt(left) == 'W') {
                    countW--;
                }
                left++;
            }
            right++;
        }

        return minRecolors;
    }
}