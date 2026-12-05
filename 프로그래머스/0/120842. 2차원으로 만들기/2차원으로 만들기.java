class Solution {
    public int[][] solution(int[] num_list, int n) {
        
        int i=num_list.length/n;
        int count=0;
        
        int[][] answer =new int[i][n];
        
        for(int r=0; r<i; r++){
            for(int c=0; c<n; c++){
                answer[r][c]=num_list[count];
                count++;
            }
        }
        
        return answer;
    }
}