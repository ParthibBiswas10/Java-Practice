class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;

        // Step 1: if any hamster has both sides blocked, it's impossible
        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                boolean leftBlocked  = (i == 0)     || arr[i - 1] == 'H';
                boolean rightBlocked = (i == n - 1) || arr[i + 1] == 'H';
                if (leftBlocked && rightBlocked) return -1;
            }
        }

        // Step 2: greedy, prefer the right side
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H') continue;

            // already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') continue;

            // prefer right: it may also feed the next hamster
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            } else {
                // right is unusable, and Step 1 guarantees the left is a free '.'
                arr[i - 1] = 'B';
                count++;
            }
        }

        return count;
    }
}