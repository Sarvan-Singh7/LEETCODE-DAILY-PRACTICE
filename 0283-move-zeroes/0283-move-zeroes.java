class Solution {
    public void moveZeroes(int[] nums) {
        int j =0;
        for(int i=0; i<nums.length;i++){
            if(nums[i] != 0){////only take care of non Zero as by swapping themselves with zeroes/nonzeroes we will do the work
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
        
    }
}