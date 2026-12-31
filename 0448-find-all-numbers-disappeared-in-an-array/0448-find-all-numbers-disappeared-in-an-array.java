class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n=nums.length;
        int arr[]=new int[n+1];
        for(int i=0;i<n;i++){
            arr[i]=0;
        }
        for(int i=0;i<n;i++){
            arr[nums[i]]++;
        }
        List<Integer> it = new ArrayList<>();
        for(int i=1;i<n+1;i++){
            if(arr[i]<=0){
                it.add(i);
            }
        }
        return it;
    }
}