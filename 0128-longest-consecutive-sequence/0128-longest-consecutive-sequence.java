class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int n : nums){
            set.add(n);
        }

        int cur = 0;
        int count = 1;
        int largeSeq = 0;
        for(int n : set){
            if(!set.contains(n - 1)){
                cur = n;
                count = 1;
            while(set.contains(cur+1)){
                cur++;
                count++;
            }
        }
        largeSeq = Math.max(largeSeq,count);
        }
    return largeSeq;
    }
}