class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, int remaining, List<Integer> current, List<List<Integer>> result)
    {
        if(remaining == 0)
        {
            result.add(new ArrayList<>(current));
            return;
        }

        for(int i = start; i <nums.length; i++)
        {
            if(nums[i] > remaining)
            {
                break;
            }
            current.add(nums[i]);
            // Pass 'i' (not i + 1) because the same number can be chosen unlimited times
            backtrack(nums, i, remaining - nums[i], current, result);
            current.remove(current.size() - 1);
        }
    }
}
