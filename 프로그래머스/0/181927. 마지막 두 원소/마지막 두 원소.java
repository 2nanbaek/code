class Solution {
    public int[] solution(int[] num_list) {
        
        int[] answer = new int[num_list.length+1];
        int[] r=new int[2];
        
        int minus=0;
        int doub=0;
        
        for(int i=0; i<2; i++){
            r[i]=num_list[num_list.length-i-1];
        }
        
        for(int c=0; c<answer.length-1; c++){
            answer[c]=num_list[c];
        }
        
        for(int k=0; k<1; k++){
            if(r[k]>r[k+1]){
                minus=r[k]-r[k+1];
                answer[answer.length-1]=minus;
            }else{
                doub=r[k]*2;
                answer[answer.length-1]=doub;
            }
        }
        
        
        
        
        return answer;
    }
}