class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates); // enables early break
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int remain, int start,
                           List<Integer> path, List<List<Integer>> result) {
        if (remain == 0) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < nums.length && nums[i] <= remain; i++) {
            path.add(nums[i]);                               // choose
            backtrack(nums, remain - nums[i], i, path, result); // explore
            path.remove(path.size() - 1);                    // undo
        }
    }
}