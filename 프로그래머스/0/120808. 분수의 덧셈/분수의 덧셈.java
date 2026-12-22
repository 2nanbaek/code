class Solution {
    public int[] solution(int numer1, int denom1, int numer2, int denom2) {
        int[] answer = new int[2];
        
        int mo=0;
        int ja=0;
        
        if(denom1>denom2){
            if(denom1%denom2==0){
                mo=denom1;
                ja=numer1+numer2*(denom1/denom2);
            }else{
                mo=denom1*denom2;
                ja=numer1*denom2+numer2*denom1;
            }
        }else if(denom2>denom1){
            if(denom2%denom1==0){
                mo=denom2;
                ja=numer2+numer1*(denom2/denom1);
            }else{
                mo=denom1*denom2;
                ja=numer1*denom2+numer2*denom1;
            }
        }else if(denom1==denom2){
           mo=denom1;
            ja=numer1+numer2;
        }
        int count=2;
        int sa=0;
        if(mo>ja){
            sa=mo;
        }else{
            sa=ja;
        }
        
        while(count!=sa){
            
               while(mo%count==0&&ja%count==0){
                   mo/=count;
                   ja/=count;
               } 
            count++;
        }
        
        answer[0]=ja;
        answer[1]=mo;
        
        return answer;
    }
}