class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        Set<Character> set = new LinkedHashSet<>();
        for(int i=0;i<s.length();i++){
            char x = s.charAt(i);
            if(set.contains(x)){
                Iterator<Character> it = set.iterator();
                while(it.hasNext()){
                    char first = it.next();
                    it.remove();
                    if(first==x)break;
                }
            }
            set.add(x);
            int currLength = set.size();
            maxLength = Math.max(currLength, maxLength);
        }
        return maxLength;
    }
}