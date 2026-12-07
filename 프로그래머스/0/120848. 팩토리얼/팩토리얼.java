class Solution {
    public int solution(int n) {
        int answer = 1;
        int fac=1;
        
        while(fac*answer<=n){
            fac=fac*answer;
            answer++;
        }
        
        return answer-1;
    }
}