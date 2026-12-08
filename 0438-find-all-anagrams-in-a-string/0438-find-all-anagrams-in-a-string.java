class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> arr = new ArrayList<>();
       
        for (int i = 0; i <= s.length() - p.length(); i++) {
            int hash[] = new int[26];
            for (int j = 0; j < p.length(); j++) {
                hash[p.charAt(j) - 'a']++;
            }
            int n = p.length() + i;
            for(int j=i; j<n && j<s.length();j++){
                hash[s.charAt(j) - 'a']--;
            }
            boolean add = true;
            for(int j=0; j<26;j++){
                if(hash[j]  != 0){
                    add = false;
                }
            }
            if(add){
                arr.add(i);
            }
        }
        return arr;
    }
}