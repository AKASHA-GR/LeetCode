class Solution {
    public int firstUniqChar(String s) {

        HashMap<Character, Integer> uniq = new HashMap<>();

        char[] ch = s.toCharArray();

        for(char value:ch){
            uniq.put(value, uniq.getOrDefault(value,0) + 1);
        }

        for(int i = 0; i < ch.length; i++){
            if(uniq.get(ch[i]) == 1){
                return i;
            }
        }
        return -1;
    }
}