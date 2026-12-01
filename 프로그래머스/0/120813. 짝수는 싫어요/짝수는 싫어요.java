class Solution {
    public int[] solution(int n) {
        
        int count=0;
        
        for(int i=1; i<=n; i++){
            if(i%2==1){
                count++;
            }
        }
        
        int[] answer = new int[count];
        
        int c=0;
        
        for(int k=1; k<=n; k++){
            if(k%2==1){
                answer[c]=k;
                c++;
            }
        }
        
        return answer;
    }
}