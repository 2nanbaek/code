class Solution {
    public String solution(int age) {
        String answer = "";
        
        String arr="abcdefghij";
        String str=String.valueOf(age);
        
        for(int i=0; i<str.length(); i++){
            answer+=arr.charAt(str.charAt(i)-'0');
        }
        
        
        return answer;
    }
}