class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26) return false;
        int n= sentence.length();
        int arr[]= new int[26];
        for(int i=0;i<n;i++){
            char ch=sentence.charAt(i);
            arr[ch-'a']++;
        }
        for(int i=0;i<26;i++){
           
            if(arr[i]<=0) return false;
        }
        return true;
    }
}