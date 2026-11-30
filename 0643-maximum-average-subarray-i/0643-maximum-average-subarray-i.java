class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max = Integer.MIN_VALUE;
        double avg = 0;
        for(int i=0;i<k;i++)
            avg+=nums[i];
           
            max=Math.max(avg,max);
        for(int i=k;i<nums.length;i++){
            avg=avg-nums[i-k]+nums[i];
           
            max=Math.max(avg,max);
        }
        return max/k;
    }
}