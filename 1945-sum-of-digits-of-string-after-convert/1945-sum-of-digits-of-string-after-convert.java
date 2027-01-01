class Solution {
    public int getLucky(String s, int k) {

        String num = "";
        int result = 0;

        for(int i = 0; i < s.length(); i++){
            int digit = s.charAt(i) - 'a' + 1;
            num += digit;
        }

        for(int j = 0; j < k; j++){
            result = 0;
            for(int value : num.toCharArray()){
                result += Character.getNumericValue(value);
            }
            num = String.valueOf(result);
        }

        return result;
    }
}