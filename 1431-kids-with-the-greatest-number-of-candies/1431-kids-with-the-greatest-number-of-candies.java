class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> al = new ArrayList<>();
        int m=0;
        for(int x : candies)
        m=Math.max(m,x);
        for(int i=0;i<candies.length;i++){
            if(candies[i]+extraCandies >= m)
            al.add(true);
            else
            al.add(false);
        }
        return al;
    }
}