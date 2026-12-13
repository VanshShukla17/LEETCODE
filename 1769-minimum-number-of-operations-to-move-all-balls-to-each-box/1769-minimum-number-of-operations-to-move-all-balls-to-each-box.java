class Solution {
    public int[] minOperations(String boxes) {
        int n= boxes.length();

        int left[] = new int[n];
        int leftCount[] = new int[n];
        int right[] = new int[n];
        int rightCount[] = new int[n];
        char[] c= boxes.toCharArray();

        for(int i=0;i<n;i++){
            if(i==0 ){
                if(c[i] == '1')
                    leftCount[i]++;
                continue;
            }else{
                leftCount[i] = leftCount[i-1];
                left[i] = left[i-1]+leftCount[i-1];
                if(c[i] == '1') leftCount[i]++;
            }
            
        }

        for(int i=n-1;i>=0;i--){
            if(i==n-1 ){
                if(c[i] == '1') 
                    rightCount[i]++;
                continue;
            }else{
                rightCount[i] = rightCount[i+1];
                right[i] = right[i+1]+rightCount[i+1];
                if(c[i] == '1') rightCount[i]++;
            }
        }


        for(int i=0;i<n;i++){
            right[i]+=left[i];
        }
        return right;
    }
}