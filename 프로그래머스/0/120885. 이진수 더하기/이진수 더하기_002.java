class Solution {
    public String solution(String bin1, String bin2) {
        String answer = "";
        
        int b1=0;
        int b2=0;
        int count=0;
        
        for(int i=bin1.length()-1; i>=0; i--){
            
            
            if(bin1.charAt(i)=='1'){
                b1+=(int)Math.pow(2,count);
            }
            count++;
        }
        count=0;
        
        for(int c=bin2.length()-1; c>=0; c--){
        
            if(bin2.charAt(c)=='1'){
                b2+=(int)Math.pow(2,count);
            }
            count++;
        }
        int sum=b1+b2;
        
        if(sum==0){
            answer= "0";
        }
        
        while(sum>0){
            answer+=sum%2+"";
            sum/=2;
        }
        
        
        StringBuilder sb=new StringBuilder(answer);
        answer=sb.reverse().toString();
        
        
        
        return answer;
    }
}