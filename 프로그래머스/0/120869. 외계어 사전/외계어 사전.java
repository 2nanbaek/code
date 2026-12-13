class Solution {
    public int solution(String[] spell, String[] dic) {
        
        int answer = 2;
        
        for(int i=0; i<dic.length; i++){
            
            if(dic[i].length()!=(spell.length)){
                continue;
            }
            
            for(int k=0; k<spell.length; k++){
                dic[i]=dic[i].replaceFirst(spell[k],"");
                
                if(dic[i].equals("")){
                answer=1;
                }
            }
        }
        
            
        
        
        return answer;
    }
}