class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> st=new Stack<>();
        int[] ans = new int[prices.length];
        int i=prices.length-1;
        while( i>=0){
            while(!st.isEmpty() && st.peek()>prices[i])
            st.pop();

            if(!st.isEmpty())
            ans[i]=prices[i]-st.peek();
            else 
            ans[i]=prices[i];
            st.push(prices[i]);
            i--;
        }
        return ans;
    }
}