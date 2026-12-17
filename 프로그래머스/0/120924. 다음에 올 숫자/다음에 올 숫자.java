class Solution {
    public int solution(int[] common) {
        int answer = 0;
        int arr[]=new int[common.length-1];
        for(int i=0; i<arr.length; i++){
            arr[i]=common[i+1]-common[i];
        }
        int n=0;
        if(arr[arr.length-1]==0||arr[arr.length-2]==0){
            answer=common[common.length-1];
        }else{
        n=arr[arr.length-1]/arr[arr.length-2];
        answer=arr[arr.length-1]*n+common[common.length-1];
        }
        return answer;
    }
}