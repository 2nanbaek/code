class Solution {
    public String solution(String letter) {
        String answer = "";
        String[] arr=letter.split(" ");
        
        String[] morse={".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        
        for(int i=0; i<arr.length; i++){
            for(int k=0; k<morse.length; k++){
                if(arr[i].equals(morse[k])){
                    answer+=(char)('a'+k);
                }
            }
        }
        
        return answer;
    }
}