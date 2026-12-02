class Solution {
    public int solution(int n) {
        int answer = 0;
        int piz=7;
        int count=2;
        
        answer++;
        
        while(piz<n){
            
            piz=7*count;
            count++;
            answer++;
        }
        
        
        return answer;
    }
}