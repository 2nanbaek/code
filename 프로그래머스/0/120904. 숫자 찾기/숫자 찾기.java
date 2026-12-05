class Solution {
    public int solution(int num, int k) {
        int answer = 0;
        
        String arr=String.valueOf(num);
        
        for(int i=0; i<arr.length(); i++){
            if(arr.charAt(i)==k+'0'){
                i++;
                answer=i;
                break;
            }else{
                answer=-1;
            }
        }
        
        return answer;
    }
}