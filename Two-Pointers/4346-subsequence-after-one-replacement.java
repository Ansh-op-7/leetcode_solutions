
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] pref = new int[n];
        int[] suff = new int[n];

        for (int i = 0; i < n; i++) {
            pref[i] = -1;
            suff[i] = -1;
        }

        int j = 0;

        for (int i = 0; i < m && j < n; i++) {
            if (s.charAt(j) == t.charAt(i)) {
                pref[j] = i;
                j++;
            }
        }

        if (j == n) return true;

        j = n - 1;

        for (int i = m - 1; i >= 0 && j >= 0; i--) {
            if (s.charAt(j) == t.charAt(i)) {
                suff[j] = i;
                j--;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];

            if (i > 0 && left == -1) continue;
            if (i < n - 1 && right == -1) continue;

            if (left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}
