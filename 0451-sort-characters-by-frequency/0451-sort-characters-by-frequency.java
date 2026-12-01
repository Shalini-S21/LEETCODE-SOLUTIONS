class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> mp = new LinkedHashMap<>();
        for(char c : s.toCharArray()){
            mp.put(c,mp.getOrDefault(c,0)+1);
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<Character> al = new ArrayList<>(mp.keySet());
        al.sort((a, b) ->mp.get(b)-mp.get(a));
        for(char c : al){
            for(int i=0;i<mp.get(c);i++)
            sb.append(c);
        }
        
        return  sb.toString();
    }
}