class Solution {
    public int findDays(int[] weights, int cap) {
        int days = 1;
        int load = 0;

        for(int i = 0; i < weights.length; i++) {
            if(load + weights[i] > cap) {
                days = days + 1;
                load = weights[i];
            } else {
                load += weights[i];
            }
        }
        return days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low = 0; 
        int high = 0;

        for(int i = 0; i < weights.length; i++) {
            low = Math.max(low , weights[i]);
            high += weights[i];
        }

        while(low <= high) {
            int mid = low + (high - low ) /2;
            int noOfD = findDays(weights, mid);

            if(noOfD <= days) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}