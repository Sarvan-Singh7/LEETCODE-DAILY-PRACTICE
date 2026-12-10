class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);///did sorting so duplicates come closer
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> helper = new ArrayList<>();
        f(candidates, target, answer, helper, 0, candidates.length);
        return answer;
    }
    ////include and exclude case and in backtracking do decrease target by the value of the nums[index]
    public static void f(int nums[], int target, List<List<Integer>> answer, List<Integer> helper, int index, int n){
        if(target == 0){              ///YE WALA BASE CASE NICHE WALE KE UPAR HI AYEGA CHECK KAR LENA
            answer.add(new ArrayList<>(helper));
            return;
        }
        if(index == n || target <0){
            
            return;///as hum out of bound na jayein
        }
        
        helper.add(nums[index]);
        ///include case
        f(nums, target - nums[index], answer, helper, index+1, n);/////do here do index++ as we cannot take a value multiple times
        helper.remove(helper.size() -1);
        ///exclude case se pehle hi duplicates ki consition lagegi as subsets mein lagayi thi boss
        int i = index+1;
        while(i<n && nums[i] == nums[i-1]){///i-1 se compare karna hai na ki (index-1) se
          
            i++;
        }
        f(nums, target, answer, helper, i,n);////WE PASSED HERE i as we have worked upon it using while loop duplicates removal.
        
    }
}