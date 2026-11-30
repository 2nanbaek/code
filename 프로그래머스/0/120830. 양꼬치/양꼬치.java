class Solution {
    public int solution(int n, int k) {
        int answer = 0;
        
        int s=n;
        
        while(s>=10){
            s=s-10;
            k--;
        }
        answer=n*12000+k*2000;
        
        return answer;
    }
}