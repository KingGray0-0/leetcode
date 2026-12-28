class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> it = new HashMap<>();
        for(char ch : s.toCharArray()){
            it.put(ch , it.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(it.get(ch)==1){
                return i;
            }
           
    }
    return -1;
    }
}