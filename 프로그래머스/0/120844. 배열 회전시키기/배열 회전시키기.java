class Solution {
    public int[] solution(int[] numbers, String direction) {
        int[] answer = new int[numbers.length];
        
        int temp=0;
        
        if(direction.equals("right")){
            for(int i=0; i<answer.length-1; i++){
                answer[i+1]=numbers[i];
            }
            answer[0]=numbers[numbers.length-1];
        }else{
            for(int k=0; k<answer.length-1; k++){
                answer[k]=numbers[k+1];
            }
            answer[answer.length-1]=numbers[0];
        }
        
        return answer;
    }
}