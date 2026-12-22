class Solution {
    public int minDeletion(String s, int k) {
               int[] arr = new int[26];

        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }

        Arrays.sort(arr);

        int distinct = 0;
        for (int x : arr) {
            if (x > 0) distinct++;
        }

        if (distinct <= k) return 0;

        int deletions = 0;
        int remove = distinct - k;

        for (int i = 0; i < 26 && remove > 0; i++) {
            if (arr[i] > 0) {
                deletions += arr[i];
                remove--;
            }
        }

        return deletions;

    }
}