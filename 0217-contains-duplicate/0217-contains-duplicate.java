class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        for(int x: nums){
            mp.put(x, mp.getOrDefault(x,0)+1);
        }
        for(int x:mp.values()){
            if(x>=2)return true;
        }
        return false;
    }
}