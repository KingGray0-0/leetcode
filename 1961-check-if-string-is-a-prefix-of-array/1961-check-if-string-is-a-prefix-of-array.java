class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String same = "";
        for(int i=0;i<words.length;i++){
            same = same + words[i];
            if(s.equals(same)) return true;
        }
        return false;
    }
}