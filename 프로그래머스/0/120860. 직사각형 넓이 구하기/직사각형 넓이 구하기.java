class Solution {
    public int solution(int[][] dots) {
        int answer = 0;
        int r=0;
        int c=0;
        
        for(int i=0; i<dots.length; i++){
            if(dots[0][0]==dots[i][0]){
                c=Math.abs(dots[0][1]-dots[i][1]);
                }else if(dots[0][1]==dots[i][1]){
                r=Math.abs(dots[0][0]-dots[i][0]);
                    }
        }
            answer=c*r;
        
        
        return answer;
    }
}