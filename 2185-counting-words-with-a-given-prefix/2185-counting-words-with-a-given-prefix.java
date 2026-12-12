class Solution {
    public int prefixCount(String[] words, String pref) {
        int n = words.length;
        int m = pref.length();
        int count =0;

        for(int i=0; i<n;i++){
            StringBuilder sb = new StringBuilder();
            String s = words[i];
            for(int j=0; j<m && j<s.length();j++){
                sb.append(s.charAt(j));
            }
            if(sb.toString().equals(pref)){
                count++;
            }
        }
        return count;
    }
}