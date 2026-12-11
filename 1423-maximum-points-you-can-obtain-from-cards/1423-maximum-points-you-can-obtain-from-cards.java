class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int l = 0;
        int r = k-1;
        int n = cardPoints.length;
        int lsum = sum(cardPoints,l,r);
        int maxSum = lsum;
        int rsum = 0;
        int rindex = n-1;
        for(int i = k-1 ; i>=0 ;i--){
            lsum-=cardPoints[i];
            rsum+=cardPoints[rindex];
            rindex--;
        maxSum = Math.max(maxSum,lsum+rsum);
        }
    return maxSum;
    }

    public static int sum(int[] nums , int start , int end){
        int sum = 0;
        while(start<=end){
            sum+=nums[start];
            start++;
        }
    return sum;
    }
}