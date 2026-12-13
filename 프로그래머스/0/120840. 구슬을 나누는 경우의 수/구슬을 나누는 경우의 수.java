class Solution {
    public int solution(int balls, int share) {
        long answer = 1;
        
        share=Math.min(share,balls-share);
        
        for(int i=0; i<share; i++){
            answer=answer*(balls-i)/(i+1);
        }
    
        
        if(balls==share){
            answer=1;
        }
        
        return (int)answer;
    }
}