class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n  = nums.length;
        int arr[] = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n;i++){
            map.put(nums[i], i);///as we can change value of map using its key
        }
        int m = operations.length;
        for(int i=0; i<m;i++){
            int old = operations[i][0];
            int new1 = operations[i][1];
            int index = map.remove(old);
            nums[index] = new1;
            map.put(new1, index);
        }
        
        return nums;
    }
}