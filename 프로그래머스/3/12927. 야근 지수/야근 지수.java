import java.util.*;
class Solution {
    public long solution(int n, int[] works) {
        long answer = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int nn = n;
        for(int i = 0; i<works.length;i++){
            pq.offer(works[i]);
        }
        while(nn>0){
            int work = 0;
            int wm = 0;
            if(pq.size()<1){
                return 0;
            }
            else if(pq.size()==1){
                work = pq.poll();
                wm = work;
            }
            else{
                wm = pq.poll();
                work = wm-pq.peek();
            }
            if(work==0){
                if(wm-work!=0){
                    pq.offer(wm-1);
                }
                nn -=1;
            }
            else if(work>nn){
                pq.offer(wm-nn);
                nn = 0;
            }
            else{
                if(wm-work!=0){
                    
                    pq.offer(wm-work);
                }
                nn -= work;
            }
        }
        while(pq.size()>0){
            answer += (long)pq.peek() * pq.poll();
        }
        return answer;
    }
}