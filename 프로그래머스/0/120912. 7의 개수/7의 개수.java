class Solution {
    public int solution(int[] array) {
        int answer = 0;
        
        for(int i=0; i<array.length; i++){
            int k=0;
            if(array[i]>=10){
                while(array[i]>=10){
                    k=array[i]%10;
                    if(k==7){
                        answer++;
                    }
                    array[i]=array[i]/10;
                }
            }
            if(array[i]==7){
                answer++;
            }
        }
        
        return answer;
    }
}