class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();

        char[] chars = s.toCharArray();

        for(int i = 0; i < chars.length; i++){
            if(stack.empty()){
                stack.push(chars[i]);
            }else{
                int diff = Math.abs(chars[i] - stack.peek());

                if(diff == 1 || diff == 25){
                    stack.pop();
                }else{
                    stack.push(chars[i]);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for(char ch:stack){
            sb.append(ch);
        }

        return sb.toString();
    }
}