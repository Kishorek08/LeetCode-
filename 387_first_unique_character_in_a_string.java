class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> mpp = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            if(!mpp.containsKey(s.charAt(i))){
                mpp.put(s.charAt(i), 1);
            }
            else{
                mpp.put(s.charAt(i), mpp.getOrDefault(s.charAt(i), 0) + 1);
            }
        }  
        for(int i = 0;i<s.length();i++){
            if(mpp.get(s.charAt(i)) == 1) return i;
        }
        return -1;
    }
}