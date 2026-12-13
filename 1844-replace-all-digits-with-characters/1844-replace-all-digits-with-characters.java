class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i>0 && Character.isDigit(s.charAt(i))){
                int a=s.charAt(i)-'0';
                sb.append((char)(s.charAt(i-1)+a));
            }
            else
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}