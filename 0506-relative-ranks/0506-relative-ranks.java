class Solution {
    public String[] findRelativeRanks(int[] score) {

        String[] result = new String[score.length];

        int[] sortedScore = score.clone();

        Arrays.sort(sortedScore);

        Map<Integer,String> ranckMap = new HashMap<>();

        int rank = 1;

        for(int i = sortedScore.length - 1; i >= 0; i--){
            int num = sortedScore[i];
          
            if(rank == 1){
                ranckMap.put(num, "Gold Medal");
            }else if(rank == 2){
                ranckMap.put(num, "Silver Medal");
            }else if(rank == 3){
                ranckMap.put(num, "Bronze Medal");
            }else{
                ranckMap.put(num, String.valueOf(rank));
            }

            rank++;
        }
        

        for(int j = 0; j < score.length; j++){
            String value = ranckMap.get(score[j]);

            result[j] = value;
        }



        return result;
        
    }
}