
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        java.util.Arrays.fill(left, -1);
        java.util.Arrays.fill(right, -1);

        // Match from left to right
        int j = 0;

        for (int i = 0; i < n && j < m; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                left[i] = j;
                j++;
            }
        }

        // Match from right to left
        j = m - 1;

        for (int i = n - 1; i >= 0 && j >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                right[i] = j;
                j--;
            }
        }

        // Already a subsequence
        if (left[n - 1] != -1) {
            return true;
        }

        // Replace first character
        if (right[1] != -1 && right[1] > 0) {
            return true;
        }

        // Replace last character
        if (left[n - 2] != -1 && left[n - 2] < m - 1) {
            return true;
        }

        // Replace a middle character
        for (int i = 1; i < n - 1; i++) {
            if (left[i - 1] != -1 &&
                right[i + 1] != -1 &&
                left[i - 1] < right[i + 1] - 1) {
                return true;
            }
        }

        return false;
    }
}
