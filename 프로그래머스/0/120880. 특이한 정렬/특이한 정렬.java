import java.util.*;

class Solution {
    public int[] solution(int[] numlist, int n) {
       
        for(int i=0; i<numlist.length; i++){
            for(int q=i+1; q<numlist.length; q++){
                if((int)Math.abs(numlist[i]-n)>(int)Math.abs(numlist[q]-n)){
                    int temp=numlist[i];
                    numlist[i]=numlist[q];
                    numlist[q]=temp;
                    
                }else if(Math.abs(numlist[i]-n)==Math.abs(numlist[q]-n)){
                    if(numlist[i]<numlist[q]){
                        int temp=numlist[i];
                        numlist[i]=numlist[q];
                        numlist[q]=temp;
                    }
                }
            }
        }
        
        
        
        return numlist;
    }
}