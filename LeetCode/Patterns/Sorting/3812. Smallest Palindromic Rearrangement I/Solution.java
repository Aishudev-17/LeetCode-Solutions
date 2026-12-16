class Solution {
    public String smallestPalindrome(String s) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        char[] ans = new char[s.length()];
        int l = 0;
        int r = s.length() - 1;

        for (int i = 0; i < 26; i++) {

            while (freq[i] >= 2) {
                ans[l++] = (char) (i + 'a');
                ans[r--] = (char) (i + 'a');
                freq[i] -= 2;
            }

            if (freq[i] == 1) {
                ans[s.length() / 2] = (char) (i + 'a');
            }
        }

        return new String(ans);
    }
}