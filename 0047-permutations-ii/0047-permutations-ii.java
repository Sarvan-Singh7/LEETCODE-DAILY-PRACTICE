class Solution {
    public static void swap(int nums[], int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public static void dfs(int nums[], int index, Set<List<Integer>> set){
        if(index == nums.length){
            List<Integer> arr = new ArrayList<>();
            for(int el : nums)arr.add(el);
            set.add(arr);
            return;
        }

        for(int i=index; i<nums.length; i++){
            swap(nums, i, index);
            dfs(nums, index+1, set);
            swap(nums, i, index);
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();
        List<Integer> arr = new ArrayList<>();
        dfs(nums, 0, set);
        return new ArrayList<>(set);
    }
}