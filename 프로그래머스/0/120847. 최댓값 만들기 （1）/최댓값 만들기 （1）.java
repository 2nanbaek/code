class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        
        int max=0;
        int max1=0;
        
        for(int i=0; i<numbers.length; i++){
            if(numbers[i]>max){
                max=numbers[i];
                
            }
        }
            for(int i1=0; i1<numbers.length; i1++){
                if(max==numbers[i1]){
                    numbers[i1]=0;
                    break;
                }
                
            }
        
        for(int k=0; k<numbers.length; k++){
            if(numbers[k]>max1){
                max1=numbers[k];
            }
        }
        answer=max*max1;
        
        return answer;
    }
}