class Solution {
    public char findTheDifference(String s, String t) {
        int n= s.length();
        int m= t.length();
        int arr[]=new int[26];
        for(int i=0;i<26;i++){
            arr[i]=0;
        }
        for(int i=0;i<n;i++){
            char ch =s.charAt(i);
            arr[ch-'a']++;
        }
         for(int i=0;i<m;i++){
            char ch =t.charAt(i);
            arr[ch-'a']--;
            if(arr[ch-'a'] < 0) return ch;
        }
        return t.charAt(0);
    }
}