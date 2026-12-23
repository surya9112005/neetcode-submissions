
class Solution {

    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        int n = candidates.length;
        List<Integer> li = new ArrayList<>();

        f(n, candidates, 0, li, target);

        return list;
    }

    public void f(int n, int[] nums, int i,
                  List<Integer> li, int t) {

        if (t == 0) {
            list.add(new ArrayList<>(li));
            return;
        }

        if (i == n) return;

        // PICK
        if (t >= nums[i]) {
            li.add(nums[i]);

            f(n, nums, i + 1, li, t - nums[i]);

            li.remove(li.size() - 1);
        }

        // NOT PICK: Skip duplicates
        int next = i + 1;

        while (next < n && nums[next] == nums[i]) {
            next++;
        }

        f(n, nums, next, li, t);
    }
}

