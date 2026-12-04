import java.util.Arrays;

class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        
        int min=0;
        int plu=0;
        
        Arrays.sort(numbers);
        
        min=numbers[0]*numbers[1];
        plu=numbers[numbers.length-2]*numbers[numbers.length-1];
        
        if(plu>min){
            answer=plu;
        }else{
            answer=min;
        }
        
        return answer;
    }
}