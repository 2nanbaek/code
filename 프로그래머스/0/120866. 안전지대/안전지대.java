class Solution {
    public int solution(int[][] board) {
        int answer = 0;
        int n=board.length;
        
        int[][] danger=new int[n][n];
        
        for(int r=0; r<n; r++){
            for(int c=0; c<n; c++){
                if((board[r][c])==1){
                    for(int i=-1; i<=1; i++){
                        for(int k=-1; k<=1; k++){
                            int nr=r+i;
                            int nc=c+k;
                      
                        if(nr>=0&&nr<n&&nc>=0&&nc<n){
                            danger[nr][nc]++;
                        }
                    }
                }
            }
        }
        }
        for(int r1=0; r1<n; r1++){
            for(int c1=0; c1<n; c1++){
                if(danger[r1][c1]==0){
                    answer++;
                }
            }
        }
        
        return answer;
    }
}