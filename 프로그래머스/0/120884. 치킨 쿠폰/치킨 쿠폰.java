class Solution {
    public int solution(int chicken) {
        int answer = 0;
        
        
        while(chicken>=10){
            int coupon=0;
            if(chicken%10!=0){
                coupon=chicken%10;
            }
            chicken=chicken/10;
            
            answer+=chicken;
            chicken+=coupon;
        }
        
        return answer;
    }
}