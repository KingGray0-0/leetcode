class Solution {
    public int bulbSwitch(int n) {
        if(n==0) return 0;
        int a=1;
        int count=0;
        while(a*a<=n){
            count++;
            a++;
        }
        return count;
    }
}