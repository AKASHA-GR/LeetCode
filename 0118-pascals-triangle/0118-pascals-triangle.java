class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> triangle = new ArrayList<>();

        List<Integer> firstRow = new ArrayList<>();
        firstRow.add(1);

        triangle.add(firstRow);

        for(int i=0;i < numRows - 1;i++){

            List<Integer> previousRow = triangle.get(i);
            List<Integer> newRow = new ArrayList<>();
            newRow.add(1);

            for (int j = 0; j < previousRow.size() -1; j++) {

                int value =  previousRow.get(j)+previousRow.get(j+1);
                newRow.add(value);
            }
            
            newRow.add(1);
            triangle.add(newRow);
        }
         return triangle;
    }
}