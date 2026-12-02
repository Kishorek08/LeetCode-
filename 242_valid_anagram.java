class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> mpp = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            if(!mpp.containsKey(s.charAt(i))){
                mpp.put(s.charAt(i), 1);
            }
            else{
                mpp.put(s.charAt(i), mpp.getOrDefault(s.charAt(i), 0) + 1);
            }
        }
        for(int i = 0;i<t.length();i++){
            if(!mpp.containsKey(t.charAt(i))) return false;
            else{
                mpp.put(t.charAt(i), mpp.get(t.charAt(i)) - 1);
            }
        }
        for(char cnt : mpp.keySet()){
            if(mpp.get(cnt) != 0) return false;
        }
        return true;
    }
}