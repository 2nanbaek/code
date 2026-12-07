import java.util.Arrays;

class Solution {
    public String solution(String s) {
        String answer = "";
        
        for(int i=0; i<s.length(); i++){
            int count=0;
            char a='a';
            a=s.charAt(i);
            for(int k=0; k<s.length();k++){
                if(a==s.charAt(k)){
                    count++;
                }
            }
            if(count==1){
                answer+=s.charAt(i);
            }
        }
        char[] arr=answer.toCharArray();
        
        Arrays.sort(arr);
        
        answer=new String(arr);
        
        return answer;
    }
}