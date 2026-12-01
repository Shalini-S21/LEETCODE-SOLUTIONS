class Solution {
    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);
        int n=nums.length;
        int arr[] = new int[n];
        int mod = 1000000007;
        arr[0]=1;
        for(int i=1;i<n;i++)
        arr[i]=(arr[i-1]*2)%mod;
        int i=0;
        int j=n-1;
        int count=0;
        while(i<=j){
            if(nums[i]+nums[j]<=target){
                count+=arr[j-i];
                count%=mod;
                i++;
            }
            else j--;
        }
        return count;
    }
}