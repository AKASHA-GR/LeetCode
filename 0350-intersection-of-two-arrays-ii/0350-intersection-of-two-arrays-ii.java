class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        List<Integer> arr1 = new ArrayList<>();
        List<Integer> intersection = new ArrayList<>();

        for(int num:nums1){
            arr1.add(num);
        }

        for(int num:nums2){
            if(arr1.contains(num)){

                intersection.add(num);

                arr1.remove(Integer.valueOf(num));
            }
        }

        int[] result = new int[intersection.size()];
        int i = 0;

        for(int num:intersection){
            result[i++] = num;
        }
        
        
        
        return result;
    }
}