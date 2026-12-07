class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length, buckets = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] == 'H') {
                if (i > 0 && s[i - 1] == 'B') continue;
                if (i + 1 < n && s[i + 1] == '.') {
                    s[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && s[i - 1] == '.') {
                    buckets++;
                } else {
                    return -1;
                }
            }
        }
        return buckets;
    }
}