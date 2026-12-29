class Solution {
    public void rotate(int[] nums, int k) {
        int n= nums.length;
        k=k%n;
        int a=0;
        int arr[]= new int[n];
        for(int i= n-k;i<n;i++){
            arr[a]=nums[i];
            a++;
        }
        for(int i=0;i<n-k;i++){
            arr[a]=nums[i];
            a++;
        }
        for(int i=0;i<n;i++){
            nums[i]=arr[i];
        }
    }
}