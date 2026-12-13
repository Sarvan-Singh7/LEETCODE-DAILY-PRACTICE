class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i=1; i<n;i+=2){
            int digit = (s.charAt(i) - '0');
            char ch = s.charAt(i-1);
            sb.append(ch);
            sb.append((char)(ch+digit));
        }
        if(n %2 !=0){
            sb.append(s.charAt(n-1));
        }
        return sb.toString();
    }
}