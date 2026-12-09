class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if (n > m) return false;

        int[] need = new int[26];
        int[] win = new int[26];
        for (int i = 0; i < n; i++) {
            need[s1.charAt(i) - 'a']++;
            win[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(need, win)) return true;

        for (int i = n; i < m; i++) {
            win[s2.charAt(i) - 'a']++;        // add right char
            win[s2.charAt(i - n) - 'a']--;    // drop left char
            if (Arrays.equals(need, win)) return true;
        }
        return false;
    }
}
