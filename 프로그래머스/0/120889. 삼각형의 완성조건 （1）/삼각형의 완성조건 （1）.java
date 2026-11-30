import java.util.*;

class Solution {
    public int solution(int[] sides) {
        int answer = 0;
        
        int max=0;
        int min=0;
        int mid=0;
        
        Arrays.sort(sides);
        
        if(sides[2]<sides[0]+sides[1]){
            answer=1;
        }else{
            answer=2;
        }
        
        
        return answer;
    }
}