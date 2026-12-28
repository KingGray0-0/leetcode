class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> it= new HashSet<>();
        for(int i : nums1){
            for(int j : nums2){
                if(i==j){
                    it.add(i);
                }
            }
        }
        int arr[]= new int[it.size()];
        int a=0;
        for(int x : it){
            arr[a]=x;
            a++;
        }
        return arr;
    }
}