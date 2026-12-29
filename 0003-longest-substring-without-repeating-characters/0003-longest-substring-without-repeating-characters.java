class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        Deque<Character> dq = new ArrayDeque<>();
        for(int i=0;i<s.length();i++){
            char x = s.charAt(i);
            if(dq.contains(x)){
                while(true){
                    if(dq.pollFirst()==x)break;
                }
            }
            dq.offerLast(x);
            int currLength = dq.size();
            maxLength = Math.max(currLength, maxLength);
        }
        return maxLength;
    }
}