
class Solution {

    List<List<Integer>> li = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {

        f(nums, 0);

        return li;
    }

    public void f(int[] nums, int i) {

        if (i == nums.length) {
            List<Integer> list = new ArrayList<>();

            for (int num : nums) {
                list.add(num);
            }

            li.add(list);
            return;
        }

        for (int j = i; j < nums.length; j++) {

            // Swap
            swap(nums, i, j);

            // Recursive call
            f(nums, i + 1);

            // Backtrack
            swap(nums, i, j);
        }
    }

    public void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

