import java.util.*;
class Solution {
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        int[][] ro = new int[N][N];
        int[] isreal = new int[N];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->(a[1]-b[1]));
        for(int i = 0;i<road.length;i++){
            int pu = road[i][2];
            if(ro[road[i][0]-1][road[i][1]-1]!=0){
                pu = Math.min(ro[road[i][0]-1][road[i][1]-1],pu);
            }
            ro[road[i][0]-1][road[i][1]-1] = pu;
            ro[road[i][1]-1][road[i][0]-1] = pu;
        }
        int[] p = {0,0};
        pq.offer(p);
        while(pq.size()>0){
            int[] node = pq.poll();
            isreal[node[0]]=1;
            for(int i = 0;i<ro.length;i++){
                if(ro[node[0]][i]!=0 && isreal[i]==0){
                    if(ro[0][i]==0 || ro[0][i]>=ro[node[0]][i]+node[1]){
                        int[] pp = {i,ro[node[0]][i]+node[1]};
                        ro[0][i]=ro[node[0]][i]+node[1];
                        pq.offer(pp);
                    }
                }
            }
        }
        for(int i =1;i<ro.length;i++){
            if(ro[0][i]==0){
                answer +=1;
            }
            else if(ro[0][i]>K){
                answer +=1;
            }
        }
        return N-answer;
    }
}