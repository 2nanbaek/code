import java.util.Arrays;

class Solution {
    public int solution(String before, String after) {
        int answer = 0;
        
        char[] b=before.toCharArray();
        char[] a=after.toCharArray();
        
        for(int i=0; i<before.length(); i++){
            b[i]=before.charAt(i);
        }
        for(int k=0; k<after.length();k++){
            a[k]=after.charAt(k);
        }
        
        Arrays.sort(b);
        Arrays.sort(a);
        
        if(Arrays.equals(b,a)){
            answer=1;
        }else{
            answer=0;
        }
        
        return answer;
    }
}