class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> total = new Stack<>();

        int result = 0;

        for(int i = 0; i < operations.length; i++){

            if(operations[i].equals("C")){

                total.pop();

            }else if(operations[i].equals("D")){

                total.push(total.peek() * 2);

            }else if(operations[i].equals("+")){

                int last = total.pop();

                int secondLast = total.peek();

                total.push(last);

                total.push(last + secondLast);

            }else{

                total.push(Integer.parseInt(operations[i]));

            }
        }

        for(int num : total){
            result += num;
        }

        return result;
    }
}