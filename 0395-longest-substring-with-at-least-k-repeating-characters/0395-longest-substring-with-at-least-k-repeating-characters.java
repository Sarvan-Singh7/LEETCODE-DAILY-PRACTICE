class Solution {
    public int longestSubstring(String s, int k) {
        int n = s.length();
        int maxLen =0;
        for(int i=0; i<n;i++){
            int hash[] = new int[26];
            int mini = 0;
            for(int j=i; j<n;j++){
                char ch = s.charAt(j);
                hash[ch - 'a']++;
                boolean toAdd = true;
                for(int l=0; l<26; l++){
                    if(hash[l] <k && hash[l] > 0){///as baki sab toh 0 hi hai na
                        toAdd = false;
                        break;
                    }
                }
                if(toAdd){
                    maxLen = Math.max(j-i+1, maxLen);
                }
            }
        }
        return maxLen;
    }
}