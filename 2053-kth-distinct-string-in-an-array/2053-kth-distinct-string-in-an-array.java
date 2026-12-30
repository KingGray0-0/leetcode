class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n= arr.length;
        HashMap<String,Integer> it = new HashMap<>();
        for(String ch : arr){
            it.put(ch , it.getOrDefault(ch,0)+1);
        }
        for(String s : arr){
            if(it.get(s)==1) {
                k--;
                if(k==0){
                    return s;
                }
            }
        }
        return "";
    }
}