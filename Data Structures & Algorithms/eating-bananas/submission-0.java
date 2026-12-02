class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int l = 1;
        int r = 0;
        for (int pile : piles) {
            r = Math.max(r, pile);
        }

        int speed = r;

        while (l <= r) {
            int k = l + (r - l) / 2;

            long totalHours = 0;

            for (int pile : piles) {
                totalHours = totalHours + (pile + k - 1) / k;
            }

            if (totalHours <= h) {
                speed = k;
                r = k - 1;
            } else {
                l = k + 1;
            }
        }

        return speed;
    }
}
