class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0;i<n;i++){
            if(!mpp.containsKey(nums[i])){
                mpp.put(nums[i], 1);
            }
            else{
                arr.add(nums[i]);
            }
        }
        return arr;
    }
}