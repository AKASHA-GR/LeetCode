class Solution 
{
    public char findTheDifference(String s, String t) 
    {
        HashMap<Character, Integer> ch1 = new HashMap<>();
        HashMap<Character, Integer> ch2 = new HashMap<>();

        char vle = ' ';
        char[] s1 = s.toCharArray();
        char[] s2 = t.toCharArray();

        for(char chS:s1){
            ch1.put(chS,ch1.getOrDefault(chS,0)+1);
        }

        for(char chT:s2){
            ch2.put(chT,ch2.getOrDefault(chT,0)+1);
        }

        for(Map.Entry<Character, Integer> entry : ch2.entrySet()){
            char key = entry.getKey();
            int value = entry.getValue();

            if(ch1.containsKey(key)){
                int value1 = ch1.get(key);
                if(value1 < value){
                    return key;
                }
            }else{
                return key;
            }
        }
        return vle;

    }
}
