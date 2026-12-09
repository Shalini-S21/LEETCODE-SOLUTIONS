class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> s = new HashSet<>();
        Set<Integer> ans = new HashSet<>();
        for(int x:nums1)
            s.add(x);
        for(int x:nums2){
            if(s.contains(x))
            ans.add(x);
        }
        int[] arr = new int[ans.size()];
        int i=0;
        for(int x:ans)
        arr[i++]=x;
        return arr;
    }
}