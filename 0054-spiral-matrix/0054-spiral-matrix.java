
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> result = new ArrayList<>();

        int rowMin = 0, rowMax = matrix.length - 1;
        int colMin = 0, colMax = matrix[0].length - 1;

        int total = matrix.length * matrix[0].length;

        while (result.size() < total) {

            // 1. Left to Right
            for (int col = colMin; col <= colMax && result.size() < total; col++) {
                result.add(matrix[rowMin][col]);
            }
            rowMin++;

            // 2. Top to Bottom
            for (int row = rowMin; row <= rowMax && result.size() < total; row++) {
                result.add(matrix[row][colMax]);
            }
            colMax--;

            // 3. Right to Left
            for (int col = colMax; col >= colMin && result.size() < total; col--) {
                result.add(matrix[rowMax][col]);
            }
            rowMax--;

            // 4. Bottom to Top
            for (int row = rowMax; row >= rowMin && result.size() < total; row--) {
                result.add(matrix[row][colMin]);
            }
            colMin++;
        }

        return result;
    }
}
