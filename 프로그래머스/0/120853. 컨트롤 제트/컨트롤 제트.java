class Solution {
    public int solution(String s) {
        int answer = 0;
        
        String[] arr=s.split(" ");
        
        for(int i=0; i<arr.length; i++){
            if(arr[i].equals("Z")){
                arr[i-1]="";
                arr[i]="";
            }else{
            answer+=Integer.parseInt(arr[i]);
            }
        }
        answer=0;
        
        for(int k=0; k<arr.length; k++){
            
            if(!arr[k].equals("")){
                answer+=Integer.parseInt(arr[k]);
            }
            
        }
        
        
        return answer;
    }
}