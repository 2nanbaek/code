class Solution {
    public int solution(String A, String B) {
        int answer = 0;
        int count=0;
        
        
        if(A.equals(B)){
                return answer;
            }
        
        for(int i=0; i<A.length(); i++){
            String C="";
            C=A.charAt(A.length()-1)+"";
            for(int k=0; k<A.length()-1; k++){
                C+=A.charAt(k)+"";
            }
            A=C;
            count++;
            if(C.equals(B)){
                return count;
            }
            
        }
        
        
        return -1;
    }
}