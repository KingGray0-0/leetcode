class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> it1= new HashMap<>();
        HashMap<Character,Integer> it2= new HashMap<>();
        if(s.length()!= t.length()){
            return false;
        }
        for(char ch : s.toCharArray()){
            it1.put(ch , it1.getOrDefault(ch,0)+ 1);
        }
        for(char ch : t.toCharArray()){
            it2.put(ch , it2.getOrDefault(ch,0)+ 1);
        }
        return  it1.equals(it2);
    }
}