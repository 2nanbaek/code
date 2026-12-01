class Solution {
    public int solution(int n) {
        int answer = 0;
        
        int k=1;
        
        while(k<n){
            
            if((k*k)==n){
                answer=1;
                break;
            }else{
                k++;
                answer=2;
            }
            
        }
        
        return answer;
    }
}