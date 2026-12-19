class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int n = words.length;
        for(int i=0; i<n;i++){
            sb.append(words[i]);
            String str = sb.toString();
            if(!s.startsWith(str))return false;
            if(str.equals(s))return true;
        }
        
        return false;
    }
}