import java.util.*;

class Solution {
    public int[] solution(int n) {
        
        ArrayList<Integer> answer =new ArrayList<>();
        
        
        int count=2;
        
        while(n!=1){
        
            if(n%count==0){
        if(!answer.contains(count)){
            answer.add(count);
        }
                n=n/count;
            }else{
                count++;
            }
        }
        int[] answer1=new int[answer.size()];
        for(int i=0; i<answer.size(); i++){
            answer1[i]=answer.get(i);
        }
        
        return answer1;
    }
}