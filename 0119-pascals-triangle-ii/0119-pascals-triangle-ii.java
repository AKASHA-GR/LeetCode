class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        List<Integer> fistRow = new ArrayList<>();
        fistRow.add(1);

        for(int i=0; i < rowIndex; i++){

            List<Integer> newRow = new ArrayList<>();
            newRow.add(1);

            for(int j = 0; j < fistRow.size() -1; j++) {

                int value = fistRow.get(j)+fistRow.get(j+1);
                newRow.add(value);
            }
            newRow.add(1);
            fistRow = newRow;;
            
        }
    return fistRow;
    }
}