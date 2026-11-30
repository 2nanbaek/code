class Solution {
    public int solution(int slice, int n) {
        int answer = 1;
        
        int k=slice;
        
        while(n>slice){
            
            slice=slice+k;
            
            answer++;
            
        }
        
        
        return answer;
    }
}