class Solution {
    public String solution(String polynomial) {
        String answer = "";
        
        String arr[]=polynomial.split(" ");
        
        int x=0;
        int num=0;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i].equals("x")){
                x++;
            }else if(arr[i].contains("x")){
                    x+=Integer.parseInt(arr[i]=arr[i].replace("x",""));
            }else if(!arr[i].equals("+")){
                num+=Integer.parseInt(arr[i]);
            }
        }
        
        if(num==0){
            answer=x+"x";
            if(x==1){
                answer="x";
            }
        }else if(x==0){
            answer=num+"";
        }else if(x==1){
            answer="x + "+num;
            }else{
        answer=x+"x"+" "+"+"+" "+num;
        }
        return answer;
    }
}