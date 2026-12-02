class Solution {
    public int missingNumber(int[] nums) {

        int result = 0;
        int n = 0;
        int m = 0;

        for(int value:nums){
            n = n ^ value;
        }

        for(int i=0;i<=nums.length;i++){
            m = m ^ i;
            
        }
        result = n ^ m;

        return result;
        
    }
}