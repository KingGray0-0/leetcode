class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> it= new ArrayList<>();
        int m= matrix.length;
        int n=matrix[0].length;
        int top =0;
        int bottom=m-1;
        int left =0;
        int right =n-1;
        while(top <= bottom && left<=right){
            for(int col = left; col<= right; col++){
                it.add(matrix[top][col]);
            }
            top++;
            for(int i=top;i<= bottom;i++){
                it.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom){
                for(int i= right;i>=left;i--){
                    it.add(matrix[bottom][i]);
                }
                bottom--;
            }
              if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    it.add(matrix[i][left]);
                }
                left++;
            }
        }
        return it;
    }
}