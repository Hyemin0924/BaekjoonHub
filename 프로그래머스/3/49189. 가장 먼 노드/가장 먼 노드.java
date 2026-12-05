import java.util.*;
class Solution {
    public int solution(int n, int[][] edge) {
        int answer = 1;
        List<Integer> m = new ArrayList<>();
        Map<Integer,Integer> ma = new HashMap<>();
        m.add(1);
        ma.put(1,1);
        while(m.size()>0){
            int a = 0;
            List<Integer> next = new ArrayList<>();
            for(int i =0;i<m.size();i++){
                for(int j =0;j<edge.length;j++){
                    if(m.get(i)==edge[j][0]){
                        if(ma.getOrDefault(edge[j][1],0)==0){
                            next.add(edge[j][1]);
                            a = a+1;
                            ma.put(edge[j][1],1);
                        }
                        
                    }
                    if(m.get(i)==edge[j][1]){
                        if(ma.getOrDefault(edge[j][0],0)==0){
                            next.add(edge[j][0]);
                            a = a+1;
                            ma.put(edge[j][0],1);
                        }
                    }
                }
            }
            if(a!=0){
                answer = a;
            }
            m = next;
        }
        return answer;
    }
}