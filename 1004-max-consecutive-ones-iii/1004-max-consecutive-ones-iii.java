class Solution {
    public int longestOnes(int[] arr, int k) {
        int n = arr.length;
        int left =0;
        int maxSize=0;
        for(int right =0 ; right<n;right++){
            if(arr[right]==0)k--;
            while(k<0){
                if(arr[left]==0)k++;
                left++;
            }
            int currSize = right-left+1;
            maxSize=Math.max(currSize,maxSize);
        }
        return maxSize;
    }
}