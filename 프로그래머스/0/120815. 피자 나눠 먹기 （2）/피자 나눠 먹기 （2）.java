class Solution {
    public int solution(int n) {
        int answer = 1;
        
        int c=6;
        
        
        while(c%n!=0){
            
            c+=6;
            
            answer++;
        }
        
        return answer;
    }
}