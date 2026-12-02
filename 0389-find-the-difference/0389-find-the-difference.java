class Solution 
{
    public char findTheDifference(String s, String t) 
    {
        int result = 0;

        String sum = s + t;

        for(char ch:sum.toCharArray()){
            result = result ^ ch;
        }

        

        return (char)result;
    }
}
