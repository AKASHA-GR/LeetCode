class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashMap<Integer, Integer> dupli = new HashMap<>();

        for(int i = 0; i < nums.length; i++){

            if(dupli.containsKey(nums[i])){
                int first = dupli.get(nums[i]);
                if(Math.abs(first - i) <= k){
                    return true;
                }
            }
            
            dupli.put(nums[i],i);
        }

        return false;
    }
}