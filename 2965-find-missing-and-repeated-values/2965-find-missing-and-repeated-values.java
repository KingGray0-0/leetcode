class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        HashMap<Integer,Integer> it =new HashMap<>();
        int n= grid.length;
        int arr[]=new int[2];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                it.put(grid[i][j], it.getOrDefault(grid[i][j],0)+1);

            }
        }
        int rep=-1;
        int mes=-1;
        for(int i=1;i<=n*n;i++){
            if(it.getOrDefault(i, 0) > 1){
                rep=i;
            }
             if(!it.containsKey(i)){
                mes=i;
            }
        }
        arr[0]=rep;
        arr[1]=mes;
        return arr;
    }
}