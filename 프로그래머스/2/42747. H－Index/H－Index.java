import java.util.*;
class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        int[] in = new int[citations.length];
        for(int i =0;i<citations.length;i++){
            in[i]= citations[i];
        }
        Arrays.sort(in);
        for(int i = in[in.length-1];i>=0;i--){
            int a = 0;
            for(int j = 0;j<in.length;j++){
                if(in[j]>=i){a= a+1;}
            }
            if(a>=i){return i;}
        }
        return answer;
    }
}