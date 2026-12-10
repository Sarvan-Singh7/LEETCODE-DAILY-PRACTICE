class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> helper = new ArrayList<>();
        f(candidates, target, answer, helper, 0, candidates.length);
        return answer;
    }
    ////include and exclude case and in backtracking do decrease target by the value of the nums[index]
    public static void f(int nums[], int target, List<List<Integer>> answer, List<Integer> helper, int index, int n){
        if(index == n || target <0){
            
            return;///as hum out of bound na jayein
        }
        if(target == 0){
            answer.add(new ArrayList<>(helper));
            return;
        }
        helper.add(nums[index]);
        ///include case
        f(nums, target - nums[index], answer, helper, index, n);/////do not do index++ as we can take a value multiple times
        helper.remove(helper.size() -1);
        ///exclude case
        f(nums, target, answer, helper, index+1,n);
        
    }
}