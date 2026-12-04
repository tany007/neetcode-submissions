class Solution {
    public int minimumRecolors(String blocks, int k) {
        char [] blockArray = blocks.toCharArray();
        int n = blockArray.length;
        int minRecolors = Integer.MAX_VALUE;
        int countW = 0;
        
        for (int i = 0; i <= n - k; i++) {
            countW = 0;
            for (int j = i; j < i + k; j++) {
                if (blockArray[j] == 'W') {
                    countW++;
                }
            }
            minRecolors = Math.min(minRecolors, countW);
        }
        return minRecolors;
    }
}