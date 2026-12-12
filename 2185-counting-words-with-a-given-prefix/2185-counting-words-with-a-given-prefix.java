// class Solution {
//     public int prefixCount(String[] words, String pref) {
//         int n = words.length;
//         int m = pref.length();
//         int count =0;

//         for(int i=0; i<n;i++){
//             StringBuilder sb = new StringBuilder();
//             String s = words[i];
//             for(int j=0; j<m && j<s.length();j++){
//                 sb.append(s.charAt(j));
//             }
//             if(sb.toString().equals(pref)){
//                 count++;
//             }
//         }
//         return count;
//     }
// }


////SOLVING USING TRIE
class TrieNode{
    TrieNode trieNode[];
    int count =0;///now instead of wordEnd we will track count of prefix on given node and mark it with the count
    TrieNode(){
        this.trieNode = new TrieNode[26];
        this.count = 0;
    }
    public boolean containsChar(char ch){
        return trieNode[ch-'a'] != null;
    }
    public TrieNode getChar(char ch){
        return trieNode[ch -'a'];
    }
    public void add(char ch){
        trieNode[ch-'a'] = new TrieNode();
    }
    public int getCount(){////extra function as here not need of wordEnd T/F
        return count;
    }
    public void incrementCount(){//////extra function created
        count++;
    }
}
class Solution {
    public int prefixCount(String[] words, String pref) {
        int n = words.length;
        int m = pref.length();
        int count =0;
        TrieNode root = new TrieNode();
        //loop on full array and store values and do work on this
        for(String word : words){
            TrieNode temp = root;
            for(char ch : word.toCharArray()){
                if(!temp.containsChar(ch)){
                    temp.add(ch);
                }
                temp = temp.getChar(ch);
                temp.incrementCount();///as jaise jaise aage badho so count increase karte jao
            }
        }
        ////now all word inserted so now just iterate on prefix and find count till it matched
        TrieNode temp  = root;
        for(char ch : pref.toCharArray()){
            if(!temp.containsChar(ch)){
                return 0;   ///agar pura prefix nahin mila so 0 return
            }
            temp = temp.getChar(ch);
        }
        return temp.getCount();///now jab prefix String puri iterate ho gyi then we will get count on that node as real Strings it can give
        
    }
}