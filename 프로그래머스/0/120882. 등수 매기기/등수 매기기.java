class Solution {
    public int[] solution(int[][] score) {
        int[] answer = new int[score.length];
        int[] avg=new int[score.length];
        
        for(int i=0; i<score.length; i++){
            avg[i]=(score[i][0]+score[i][1]);
        }
        
        for(int k=0; k<avg.length; k++){
            int c=1;
            for(int t=0; t<avg.length; t++){
            if(avg[k]<avg[t]){
                c++;
                }
            }
            answer[k]=c;
        }
    
        
        return answer;
    }
}