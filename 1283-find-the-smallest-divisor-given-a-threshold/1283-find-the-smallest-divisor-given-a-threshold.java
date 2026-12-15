class Solution {
    public int sumBy(int[] nums, int div) {
        int n = nums.length;
        int sum = 0;

        for(int i = 0; i < n; i ++) {
            sum += Math.ceil((double)nums[i]/(double)div);
        }
        return sum;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;

        if(n > threshold) return -1;

        int low = 0; 
        int high = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            high = Math.max(high, nums[i]);
        }

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(sumBy(nums,mid) <= threshold) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}