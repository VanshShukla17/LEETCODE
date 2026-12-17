class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int n=nums.length;
        int ans=1;
        int i=0;
        while(i<n){
            int r=(nums[i]%k+k)%k;
            int j=i;
            while(j<n&&((nums[j]%k)+k)%k==r){
                j++;
            }
            int len=j-i;
            int x=k/gcd(r,k);
            ans=Math.max(ans,((len-1)/x)*x+1);
            i=j;
        }
        return ans;
    }
    public int gcd(int a,int b){
        while(b>0){
            int temp=a%b;
            a=b;
            b=temp;
        }
        return a;
    }
}