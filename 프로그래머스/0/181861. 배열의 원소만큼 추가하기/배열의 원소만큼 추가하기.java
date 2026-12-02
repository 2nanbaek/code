class Solution {
    public int[] solution(int[] arr) {
        
        int count=0;
        
        for(int i=0; i<arr.length; i++){
            
            for(int k=0; k<arr[i]; k++){
                count++;
            }
            
        }
        
        int[] answer = new int[count];
        
        int l=0;
        
        for(int j=0; j<arr.length; j++){
            
            for(int m=0; m<arr[j]; m++){
                
                answer[l]=arr[j];
                l++;
                
            }
            
        }
        
        
        
        
        return answer;
    }
}