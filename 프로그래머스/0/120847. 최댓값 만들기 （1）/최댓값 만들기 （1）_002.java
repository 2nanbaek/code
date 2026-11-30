class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        
        int max=0;
        int max1=0;
        int l=0;
        
        for(int i=0; i<numbers.length; i++){
            if(numbers[i]>max){
                max=numbers[i];
                l=i;
                
            }
        }
        numbers[l]=0;
            
        
        for(int k=0; k<numbers.length; k++){
            if(numbers[k]>max1){
                max1=numbers[k];
            }
        }
        answer=max*max1;
        
        return answer;
    }
}