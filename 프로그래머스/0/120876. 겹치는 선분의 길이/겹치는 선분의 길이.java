class Solution {
    public int solution(int[][] lines) {
        int answer = 0;
        
        int[] arr=new int[201];
        
        for(int i=0; i<lines.length; i++){
            for(int k=lines[i][0]; k<lines[i][1]; k++){
                arr[k+100]++;
            }
        }
        for(int c=0; c<arr.length; c++){
            if(arr[c]>=2){
                answer++;
            }
            
        }
        
        
        return answer;
    }
}