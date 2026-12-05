class Solution {
    public String solution(String my_string, int num1, int num2) {
        String answer = "";
        
        char[] arr=my_string.toCharArray();
        
        for(int i=0; i<num1; i++){
            answer+=arr[i]+"";
        }
        answer+=arr[num2]+"";
        
        for(int k=num1+1; k<num2; k++){
            answer+=arr[k]+"";
        }
        
        answer+=arr[num1]+"";
        
        for(int c=num2+1; c<arr.length; c++){
            answer+=arr[c]+"";
        }
        
        
        return answer;
    }
}