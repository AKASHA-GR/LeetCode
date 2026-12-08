class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            ans[i] = nums[i]; 
        }

        int index = 0;
        int[] merged = new int[ans.length + nums.length];

        for(int element:ans){
            merged[index++] = element;
        }

        for(int element:nums){
            merged[index++] = element;
        }

        return merged;
    }
}