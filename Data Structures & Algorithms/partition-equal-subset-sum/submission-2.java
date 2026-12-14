
class Solution {

    public boolean canPartition(int[] nums) {

        int n = nums.length;
        int sum = 0;

        for(int x : nums) {
            sum += x;
        }
        if(sum % 2 != 0) return false;

        int target = sum / 2;

        Boolean[][] dp = new Boolean[n][target + 1];

        return f(nums, 0, target, dp);
    }

    public static boolean f(int[] nums, int i, int target, Boolean[][] dp) {
        if(target == 0) return true;

        if(i == nums.length) return false;

        if(dp[i][target] != null) {
            return dp[i][target];
        }
        boolean pick = false;

        if(nums[i] <= target) {
            pick = f(nums, i + 1, target - nums[i], dp);
        }
        boolean notpick = f(nums, i + 1, target, dp);

        return dp[i][target] = pick || notpick;
    }
}
