import java.util.*;
class Solution {
    public int[] solution(String[] operations) {
        
        int[] answer = new int[2];
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        PriorityQueue<Integer> rq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i<operations.length;i++){
            String[] Part = operations[i].split(" ");
            if(Part[0].equals("I")){
                pq.offer(Integer.parseInt(Part[1]));
                rq.offer(Integer.parseInt(Part[1]));
            }
            if(Part[0].equals("D")){
                if(Part[1].equals("1")){
                    if(rq.size()>0 && pq.size()>0){
                            pq.remove(rq.poll());
                    }
                }
                if(Part[1].equals("-1")){
                    if(rq.size()>0 && pq.size()>0){
                        rq.remove(pq.poll());
                    }
                }
            }
            
        }
        if(rq.size()>0){
            answer[1]=pq.poll();
            answer[0]=rq.poll();
        }
        return answer;
    }
}