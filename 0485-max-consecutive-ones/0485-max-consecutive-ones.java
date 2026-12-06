class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxi =0;
        int count =0;
        for(int i=0; i<nums.length;i++){
            if(nums[i] == 1){
                count++;
            }
            else{
                maxi = Math.max(count, maxi);
                count =0;
            }
        }
        maxi = Math.max(maxi, count);
        return maxi;
    }
}