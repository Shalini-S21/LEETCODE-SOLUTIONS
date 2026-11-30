class Solution {
    public int findLHS(int[] nums) {
      Map<Integer,Integer> mp = new HashMap<>();
      for(int x : nums){
        mp.put(x,mp.getOrDefault(x,0)+1);
      }
      int count = 0;
      for(int x : mp.keySet()){
        if(mp.containsKey(x+1))
        count=Math.max(count,mp.get(x)+mp.get(x+1));
      }
      return count;
    }
}