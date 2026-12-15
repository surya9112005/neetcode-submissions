
class Solution {

    Boolean[] dp;

    public boolean wordBreak(String s, List<String> wordDict) {

        dp = new Boolean[s.length()];

        return dfs(s, wordDict, 0);
    }

    public boolean dfs(String s, List<String> word, int i) {

        if (i == s.length()) {
            return true;
        }

        // Already calculated
        if (dp[i] != null) {
            return dp[i];
        }

        for (String w : word) {

            if (i + w.length() <= s.length() &&
                s.substring(i, i + w.length()).equals(w)) {

                boolean result = dfs(s, word, i + w.length());

                if (result == true) {
                    return dp[i] = true;
                }
            }
        }

        return dp[i] = false;
    }
}
