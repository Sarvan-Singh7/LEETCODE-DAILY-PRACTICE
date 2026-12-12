class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);//sort so can get increase and decrease easily
        long min1 = nums[0];
        long min2 = nums[1];
        long max1 = nums[n-1];
        long max2 = nums[n-2];
        long ans = 100000;
        long curr1 = min1 * min2 * ans;  ///dono chote measn dono hi minus mein hinge so multiply se plus mein hi jange
        long curr2 = max1 * max2 * ans;  ///both max values
        long curr3 = min1 * max1 * ans * -1;///to maximize product we multiply with -1 as min1 might be negative
        return Math.max(curr1, Math.max(curr2, curr3));
    }
}