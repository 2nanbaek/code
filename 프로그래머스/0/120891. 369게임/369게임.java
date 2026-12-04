class Solution {
    public int solution(int order) {
        int answer = 0;
        
        int rem=0;
        
        while(order>10){
            rem=order%10;
            order/=10;
            if(rem==3||rem==6||rem==9){
                answer++;
            }
            
        }
        if(order<10){
            rem=order%10;
            order/=10;
            if(rem==3||rem==6||rem==9){
                answer++;
            }
        }
        
        return answer;
    }
}