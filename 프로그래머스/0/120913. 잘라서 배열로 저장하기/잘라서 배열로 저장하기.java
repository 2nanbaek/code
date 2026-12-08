class Solution {
    public String[] solution(String my_str, int n) {
        
        int k=0;
        if(my_str.length()%n!=0){
            k++;
        }
        
        String[] answer = new String[my_str.length()/n+k];
        
        int c=n;
        int j=0;
        
        for(int i=0; i<answer.length; i++){
            c=Math.min(j+n,my_str.length());
            answer[i]=my_str.substring(j,c);
            
            j+=n;
        }
        return answer;
    }
}