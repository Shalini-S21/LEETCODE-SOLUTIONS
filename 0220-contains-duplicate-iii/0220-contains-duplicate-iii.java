class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
    TreeSet<Long> s = new TreeSet<>();

    for (int i = 0; i < nums.length; i++) {
        long num = nums[i];

        Long diff = s.floor((long) num + valueDiff);

        if (diff != null && diff >= num - valueDiff) {
            return true;
        }

        s.add(num);

        if (s.size() > indexDiff) {
            s.remove((long) nums[i - indexDiff]);
        }
    }

    return false;
    }   
 
}      
       
       
       
       
       
       
        // int n = nums.length;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(Math.abs(i-j)<=indexDiff && Math.abs(nums[i]-nums[j])<=valueDiff)
        //         return true;
        //     }
        // }
        // return false;
    