class Solution {
    public boolean checkPalin(String s, int i, int j) {
    while (i < j) {
        if (s.charAt(i) != s.charAt(j))
            return false;
        i++;
        j--;
    }
    return true;
}

public String longestPalindrome(String s) {
    int maxlen = 1;
    String str = s.substring(0, 1);

    for (int i = 0; i < s.length(); i++) {
        for (int j = i + maxlen; j <= s.length(); j++) {
            if (checkPalin(s, i, j - 1) && j - i > maxlen) {
                maxlen = j - i;
                str = s.substring(i, j);
            }
        }
    }
    return str;
}
}