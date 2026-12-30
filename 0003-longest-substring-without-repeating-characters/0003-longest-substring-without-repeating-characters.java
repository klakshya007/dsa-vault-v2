class Solution {
    public int lengthOfLongestSubstring(String s) {
            Set<Character> set = new LinkedHashSet<>();
            int left = 0;
            int maxLen =0;
            for(int i=0;i<s.length();i++){
                char x = s.charAt(i);
                while(set.contains(x)){
                    set.remove(s.charAt(left));
                    left++;
                }
                set.add(x);
                maxLen  = Math.max(maxLen,i-left+1);
            }
            return maxLen;
    }
}