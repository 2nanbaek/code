class Solution {
    public int solution(int hp) {
        int answer = 0;
        
        while(hp!=0){
        
        if(hp>=5){
            hp=hp-5;
            answer++;
            }
            else if(5>hp&&hp>=3){
                hp=hp-3;
                answer++;
            }else if(3>hp&&hp>=1){
                hp=hp-1;
                answer++;
            }
        }
        return answer;
    }
}