class Solution 
{
    public char findTheDifference(String s, String t) 
    {

        char[] s1 = s.toCharArray();
        char[] s2 = t.toCharArray();

        HashMap<Character, Integer> check = new HashMap<>();

        for(char chS:s1){
            check.put(chS,check.getOrDefault(chS,0)+1);
        }

        for(char chT:s2){
            check.put(chT,check.getOrDefault(chT,0)-1);
        }

        for(Map.Entry<Character, Integer> entry : check.entrySet()){
            char key = entry.getKey();
            int value = entry.getValue();

            if(check.get(key) != 0){
                return key;
            }
        }

        return ' ';
    }
}
