class Solution {
    public int solution(int n) {
        int answer = 0;
        int count=0;
        int a=0;
        
        while(count<n){
            
            answer++;
            
            while(String.valueOf(answer).contains("3")||answer%3==0){
                answer++;
            }
            count++;
        }
        
        return answer;
    }
}