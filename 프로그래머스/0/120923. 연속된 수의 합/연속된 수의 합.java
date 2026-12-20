class Solution {
    public int[] solution(int num, int total) {
        int[] answer = new int[num];
        
        int q=(total-(num*(num-1))/2)/num;
        
        
        for(int i=0; i<num; i++){
            answer[i]=q;
            q++;
        }
        
        return answer;
    }
}