class Solution {
    public String solution(String my_string) {
        String answer = "";
        
        for(int i=0; i<my_string.length(); i++){
            char c='a';
            c=my_string.charAt(i);
            int count=0;
            
            for(int k=0; k<i; k++){
                if(c==my_string.charAt(k)){
                    count++;
                    break;
                }
            }
            if(count==0) {
                answer+=c;
            }
        }
        
        return answer;
    }
}