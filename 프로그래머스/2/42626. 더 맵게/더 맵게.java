import java.util.*;
class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        PriorityQueue<Integer> p  = new PriorityQueue<>();
        for(int i = 0;i<scoville.length;i++){
            p.offer(scoville[i]);
        }
        while(p.peek()<K){
            if(p.size()<=1){
                return -1;
            }
            p.offer(p.poll()+(p.poll()*2));
            answer = answer +1;
        }
        return answer;
    }
}