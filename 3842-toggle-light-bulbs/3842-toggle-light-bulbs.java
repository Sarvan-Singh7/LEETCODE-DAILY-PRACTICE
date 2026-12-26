class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int hash[] = new int[101];
        for(int i=0; i<bulbs.size();i++){
            hash[bulbs.get(i)]++;
        }
        List<Integer> answer = new ArrayList<>();
        for(int i =0; i<101; i++){
            if(hash[i] !=0 && hash[i] %2 !=0){
                answer.add(i);
            }
        }
        return answer;
    }
}