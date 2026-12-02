import java.util.*;
class Solution {
    public int solution(int n, int[][] computers) {
        int answer = 0;
        int[] iscount = new int[computers.length];
        
        for(int ind =0; ind<computers.length;ind++){
            if(iscount[ind]==0){
                answer +=1;
                List<Integer> net = new ArrayList<>();
                net.add(ind);
                while(net.size()>0){
                    List<Integer> next = new ArrayList<>();
                    for(int i = 0;i<net.size();i++){
                        for(int j = 0; j<computers.length;j++){
                            if(computers[net.get(i)][j]==1){
                                if(iscount[j]==0){
                                    next.add(j);
                                    iscount[j]=1;
                                }
                            }
                        }
                    }
                    net = next;
                }
            }
        } 
            
        
        
        return answer;
    }
}