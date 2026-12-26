class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        int cnt = 0;
        for(int i = 0;i<startGene.length();i++){
            if(startGene.charAt(i) != endGene.charAt(i)) cnt++;
        }
        if(bank.length == 0) return -1;
        return cnt;
    }
}