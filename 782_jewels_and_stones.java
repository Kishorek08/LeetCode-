class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int n = jewels.length();
        int m = stones.length();
        HashSet<Character> mpp = new HashSet<>();
        for(int i = 0;i<n;i++){
            if(!mpp.contains(jewels.charAt(i))){
                 mpp.add(jewels.charAt(i));
            }
        }
        int cnt = 0;
        for(char c : mpp){
            for(int i = 0;i<m;i++){
                if(stones.charAt(i) == c) cnt++;
            }
        }
        return cnt;
    }
}