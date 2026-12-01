class Solution {
    public int singleNumber(int[] nums) {

        HashMap<Integer, Integer> check = new HashMap<>();

        for(int num:nums){
            check.put(num,check.getOrDefault(num,0)+1);
        }

        for(int value:nums){
            if(check.get(value) == 1){
                return value;
            }
        }

        return -1;
        
    }
}