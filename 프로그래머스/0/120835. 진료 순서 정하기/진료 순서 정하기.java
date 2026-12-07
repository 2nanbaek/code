class Solution {
    public int[] solution(int[] emergency) {
        int[] answer = new int[emergency.length];
        
        
        
        for(int i=0; i<emergency.length; i++){
            int count=0;
            for(int k=0; k<emergency.length; k++){
                if(emergency[i]<=emergency[k]){
                    count++;
                }
            }
            answer[i]=count;
        }
        
        return answer;
    }
}