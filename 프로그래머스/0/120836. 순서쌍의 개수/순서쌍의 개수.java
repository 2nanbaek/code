class Solution {
    public int solution(int n) {
        int answer = 0;
        
        int k=1;
        
        while(k<=n){
        if(n%k==0){
            
            answer++;
            
            k++;
            }
            else{
                k++;
            }
        }
        
        return answer;
    }
}