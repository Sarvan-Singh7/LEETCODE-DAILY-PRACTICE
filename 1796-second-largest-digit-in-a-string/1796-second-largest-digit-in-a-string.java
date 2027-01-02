class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int maxi = -1;
        int sMaxi = -1;
        for(int i=0; i<n;i++){
            char ch = s.charAt(i);
            if(!Character.isDigit(ch))continue;
            if((int)ch -'0' > maxi ){
                sMaxi = maxi;
                maxi = (int)ch -'0';
            }
            else if((int)ch -'0' != maxi && (int)ch -'0' > sMaxi){
                sMaxi = (int)ch -'0';
            }
        }
        return sMaxi;
    }
}