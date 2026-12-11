class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double avg = 0.00;
        int l = 0;
        int r = k - 1;
        int sum = sum(nums, l, r);
        int n = nums.length;
        int maxSum = sum;
        while (r < n-1) {
            sum -= nums[l];
            l++;
            r++;
            sum += nums[r];
            maxSum = Math.max(maxSum, sum);
        }
        avg = (double) maxSum / k;
        return avg;
    }

    public static int sum(int[] nums, int start, int end) {
        int sum = 0;
        while (start <= end) {
            sum += nums[start];
            start++;
        }
        return sum;
    }
}