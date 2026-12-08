class Solution {
    public int solution(int[] array, int n) {
        int answer = 0;
        
        int[] arr=new int[array.length];
        
        for(int i=0; i<array.length; i++){
            arr[i]=Math.abs(n-array[i]);
        }
        int min=101;
        
        for(int k=0; k<arr.length; k++){
            if(arr[k]<min||(arr[k]==min&&answer>array[k])){
                min=arr[k];
                answer=array[k];
            }
        }
        
        
        return answer;
    }
}