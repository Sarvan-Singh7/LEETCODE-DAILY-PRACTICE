class Solution {
    public int maxProduct(int[] nums) {
        int maxi = Integer.MIN_VALUE;
        int prefix =1;
        int suffix =1;
        int n = nums.length;
        for(int i=0; i<n;i++){///Not proper Kadane but it is a prefix suffix solved
            //as on multiply with 0 we got 0
            if(prefix == 0)prefix = 1;///not to do less than case
            if(suffix == 0)suffix =1;
            ///ugar even number of negaties hue so pura array ki multiplication is answer;
            //agar odd number of negatives so skip one negative and see agar kissi ek side baki negative cancel each other so that +ve answer
            ///agar 0 so reupdate prefix and suffix
            prefix = prefix * nums[i];
            suffix = suffix * nums[n-i-1];
            ///always count maxi in each go

            maxi = Math.max(maxi, Math.max(prefix, suffix));
        }
        return maxi;
    }
}