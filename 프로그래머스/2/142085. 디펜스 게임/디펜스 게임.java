import java.util.*;
class Solution {
    public int solution(int n, int k, int[] enemy) {
        int answer = 0;
        int nn = n;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i =0;i<enemy.length;i++){
            if(nn-enemy[i]>=0){
                nn= nn-enemy[i];
                pq.offer(enemy[i]);
            }
            else{
                if(k>0){
                    pq.offer(enemy[i]);
                    k = k -1;
                    nn = nn - enemy[i];
                    nn = nn +  pq.poll();
                }
                else{
                    return answer;
                }
            }
            answer = answer +1;
        }
        return answer;
    }
}