class Solution {
    public int myAtoi(String s) {
        int sign=1;
        long res=0;
        int i=0;
        int n=s.length();
        while(i<n && s.charAt(i)==' '){
            i++;
        }
        if(i<n && s.charAt(i)=='-'){
            sign=-1;
            i++;
        }
        else if(i<n && s.charAt(i)=='+'){
            i++;
        }
            while(i<n && Character.isDigit(s.charAt(i))){
                int dig=s.charAt(i)-'0';
                res=res*10+dig;
                if(res*sign > Integer.MAX_VALUE){
                    return Integer.MAX_VALUE;
                }
                else if(res*sign < Integer.MIN_VALUE){
                    return Integer.MIN_VALUE;
                }
                i++;
            }
        
        return (int)(res*sign);
    }
}