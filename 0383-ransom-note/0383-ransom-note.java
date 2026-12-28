class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character,Integer> mp1 = new HashMap<>();
        Map<Character,Integer> mp2 = new HashMap<>();
        for(int i=0;i<ransomNote.length();i++){
            char x = ransomNote.charAt(i);
            mp1.put(x,mp1.getOrDefault(x,0)+1);
        }
        for(int i=0;i<magazine.length();i++){
            char y = magazine.charAt(i);
            mp2.put(y,mp2.getOrDefault(y,0)+1);
        }
        for(Map.Entry<Character,Integer>entry:mp1.entrySet()){
            char z = entry.getKey();
            int freq = entry.getValue();
            int freq2 = mp2.getOrDefault(z,0);
            if(freq>freq2)return false;
        }
        return true;
    }
}