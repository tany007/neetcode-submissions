class Solution {
    public int minimumRecolors(String blocks, int k) {
        int l = 0, recolor = 0;
        int result = k;
        int n = blocks.length();

        for(int r=0; r<n;r++) {
            if(blocks.charAt(r) == 'W'){
                recolor++;
            }
            if (r-l+1 ==k){
                result = Math.min(result, recolor);
                if (blocks.charAt(l) == 'W'){
                    recolor--;
                }
                l++;
            }
        }
        return result;
    }
}