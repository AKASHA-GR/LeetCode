class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        Set<Integer> arr1 = new HashSet<>();
        Set<Integer> arr2 = new HashSet<>();
        
        for(int num:nums1){
            arr1.add(num);
        }

        for(int num:nums2){
            arr2.add(num);
        }

        Set<Integer> intersection = new HashSet<>(arr1);
        intersection.retainAll(arr2);

        int[] result = new int[intersection.size()];
        int i = 0;

        for(int num:intersection){
            result[i++] = num;
        }


        return result;
    }
}