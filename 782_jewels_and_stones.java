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
        for (int i = 0; i < m; i++) {
            if (mpp.contains(stones.charAt(i))) {
                cnt++;
            }
        }
        return cnt;
    }
}