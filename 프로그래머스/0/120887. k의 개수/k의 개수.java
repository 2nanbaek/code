class Solution {
    public int solution(int i, int j, int k) {
        int answer = 0;
        
        for(;i<=j;i++){
            int num=i;
            while(num>=10){
                
                if(num%10==k){
                    answer++;
                }
                num=num/10;
            }
            if(num==k){
                answer++;
            }
        }
        
        return answer;
    }
}