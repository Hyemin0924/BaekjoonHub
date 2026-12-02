import java.util.*;
class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        int[] peo = people;
        Arrays.sort(peo);
        int s = 0;
        int e = peo.length-1;
        while(s<e){
            answer +=1;
            if(peo[s]+peo[e]<=limit){
                s = s+1;
                e = e-1;
            }
            else{
                e = e-1;
            }
        }
        if(e==s){
            answer +=1;
        }
        return answer;
    }
}