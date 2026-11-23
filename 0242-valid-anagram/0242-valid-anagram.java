class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length() != t.length()){
            return false;
        }

        s = s.toLowerCase().trim();
        t = t.toLowerCase().trim();

        int[] alp = new int[26];

        for(int i=0;i<s.length();i++){
            alp[s.charAt(i) - 'a']++;
            alp[t.charAt(i) - 'a']--;
        }

        for(int num:alp){
            if(num != 0){
                return false;
            }
        }

        return true;
    }
}