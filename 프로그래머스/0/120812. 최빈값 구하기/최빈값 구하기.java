class Solution {
    public int solution(int[] array) {
        int answer = 0;
        int arr[]=new int[1000];
        int max=0;
        int count=0;
        int num=0;
        
        for(int i=0; i<array.length; i++){
            num=array[i];
            arr[num]++;
            if(arr[num]>max){
                max=arr[num];
                answer=num;
            }else if(arr[num]==max){
                answer=-1;
            }
        }
        
        
        return answer;
    }
}