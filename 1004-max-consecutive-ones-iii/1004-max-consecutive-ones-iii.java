class Solution {
    public int longestOnes(int[] nums, int k) {
        int maxLength = 0;
        List<Integer> list = new LinkedList<>();
        int initialK=k;
        int currLength=0;
        for(int i=0;i<nums.length;i++){
            int x=nums[i];
            if(x==1){
                list.add(x);
                currLength++;
            }
            else if(x==0){
                if(initialK==0){
                    list.clear();
                    currLength=0;
                    continue;
                }
                else if (k>0){
                    k--;
                    currLength++;
                }
                else if (k==0){
                    Iterator<Integer> it = list.iterator();
                    while(it.hasNext()){
                        int y = it.next();
                        it.remove();
                        currLength--;
                        if(y==0)break;
                    }
                currLength++;
                }
                list.add(x);
            }
            maxLength = Math.max(currLength,maxLength);
            }
        return maxLength;
        }
}