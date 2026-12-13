class Solution {
    public int[] solution(String[] keyinput, int[] board) {
        int[] answer = new int[2];
        
        int a=0;
        int b=0;
        
        for(int i=0; i<keyinput.length; i++){
            if(keyinput[i].equals("left")){
                if(a>-board[0]/2){
                a--;
                }
            }else if(keyinput[i].equals("right")){
                if(a<board[0]/2){
                    a++;
                }
            }else if(keyinput[i].equals("up")){
                if(b<board[1]/2){
                    b++;
                }
            }else if(keyinput[i].equals("down")){
                if(b>-board[1]/2){
                    b--;
                }
            }
        }
        answer[0]=a;
        answer[1]=b;
        
        return answer;
    }
}