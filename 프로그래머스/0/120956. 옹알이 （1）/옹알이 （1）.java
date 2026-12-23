class Solution {
    public int solution(String[] babbling) {
        int answer = 0;
        
        
        for(int i=0; i<babbling.length; i++){
            String arr=babbling[i];
            
            while(!arr.equals("")){
            if(arr.startsWith("aya")){
                arr=arr.substring(3);
            }else if(arr.startsWith("ye")){
                arr=arr.substring(2);
            }else if(arr.startsWith("woo")){
                arr=arr.substring(3);
            }else if(arr.startsWith("ma")){
                arr=arr.substring(2);
                }else{
                break;
            }
            }
            if(arr.equals("")){
            answer++;
        }
        }
        
        
        
        
        return answer;
    }
}