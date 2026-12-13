class Solution {
    public int solution(int[] sides) {
        int answer = 0;
        
        int a=0;
        int b=0;
        int max=0;
        int min=1000;
        
        for(int i=0; i<sides.length; i++){
           if(sides[i]>max){
               max=sides[i];
           }
        }
        for(int k=0; k<sides.length; k++){
            if(sides[k]<min){
                min=sides[k];
            }
        }
        for(int c=max-min+1; c<=max; c++){
            a++;
        }
        for(int d=max+min-1; d>max; d--){
            b++;
        }
        answer=a+b;
        
        return answer;
    }
}