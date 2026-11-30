import java.util.*;
class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        int loc = location;
        List<Integer> q = new ArrayList<>();
        int s = 0;
        int p =0;
        for(int i=0;i<priorities.length;i++){
            q.add(priorities[i]);
        }
        while(s<q.size()){
            int j = 0;
            int ismax = 1;
            while(j+s<q.size() && ismax ==1){
                if(q.get(s) < q.get(s+j)){
                    j +=1;
                    ismax =0;
                }
                else{
                    j +=1;
                }
            }
            
            if(ismax==0){
                if(loc == s){
                    loc = q.size();
                }
                q.add(q.get(s));                
                s = s+1;
            }
            else{
                p = p+1;
                if(loc ==s){
                    return p;
                }
                s = s+1;
            }
            
        }
        
        return answer;
    }
}