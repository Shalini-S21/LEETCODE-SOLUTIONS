class Solution {
    public int pivotIndex(int[] nums) {
        int tot=0;
        int lsum=0;
        int rsum=0;
        for(int x:nums)
        tot+=x;
        for(int i=0;i<nums.length;i++){
            rsum=tot-lsum-nums[i];
            if(lsum==rsum)
                return i;
            lsum+=nums[i];
        }
        return -1;
    }
}