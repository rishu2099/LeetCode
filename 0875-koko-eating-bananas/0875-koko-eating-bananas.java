
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = findMax(piles);

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int totalH = calculateTotalHours(piles, mid);

            if (totalH <= h) {
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Find maximum element
    public int findMax(int[] piles) {
        int maxi = Integer.MIN_VALUE;

        for (int i = 0; i < piles.length; i++) {
            maxi = Math.max(maxi, piles[i]);
        }

        return maxi;
    }

    // Calculate total hours
    public int calculateTotalHours(int[] piles, int hourly) {
        int totalH = 0;

        for (int i = 0; i < piles.length; i++) {
            totalH += Math.ceil((double) piles[i] / (double) hourly);
        }

        return totalH;
    }
}
