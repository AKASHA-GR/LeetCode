class Solution {
    public String reverseVowels(String s) {

        char[] str = s.toCharArray();

       int left = 0;
       int right = str.length - 1;

       while(left < right){

        char n = str[left];
        char m = str[right];

        if(n != 'a' && n != 'e' && n != 'i' && n != 'o' && n != 'u' &&
            n != 'A' && n != 'E' && n != 'I' && n != 'O' && n != 'U'){

                left++;

            }else if(m != 'a' && m != 'e' && m != 'i' && m != 'o' && m != 'u' &&
                    m != 'A' && m != 'E' && m != 'I' && m != 'O' && m != 'U'){
                    right--;
            }
            else{
                char temp = str[left];
                str[left] = str[right];
                str[right] = temp;

                left++;
                right--;
            }      
       }
        
        return new String(str);
    }
}