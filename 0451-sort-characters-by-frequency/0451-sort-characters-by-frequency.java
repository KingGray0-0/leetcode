class Solution {
    public String frequencySort(String s) {
     int n= s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
             map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        Character [] arr =new Character[n];
        for(int i=0;i<n;i++){
            arr[i]=s.charAt(i);

        }
        Arrays.sort(arr,(a,b) -> {
            int freqcomp = Integer.compare(map.get(b),map.get(a));
            if(freqcomp != 0){
                return freqcomp;
            }
            return Character.compare(a,b);
        });
        StringBuilder res = new StringBuilder();
        for(char ch : arr){
            res.append(ch);
        }
        return res.toString();
        
    }
}