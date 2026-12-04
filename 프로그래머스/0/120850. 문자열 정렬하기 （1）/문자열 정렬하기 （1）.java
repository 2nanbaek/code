import java.util.*;

class Solution {
    public int[] solution(String my_string) {
        
        my_string=my_string.replaceAll("[a-z]","");
        
        char[] arr=my_string.toCharArray();
        
        Arrays.sort(arr);
        
        int[] answer=new int[my_string.length()];
        
        for(int i=0; i<answer.length; i++){
            answer[i]=Character.getNumericValue(arr[i]);
        }
        
        return answer;
    }
}