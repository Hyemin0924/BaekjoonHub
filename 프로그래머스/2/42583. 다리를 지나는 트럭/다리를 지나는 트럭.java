import java.util.*;
class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int answer = 0;
        int currentweight = 0;
        Queue<Integer> truck = new ArrayDeque<>();
        int i = 0;
        for(int j = 0; j<bridge_length;j++){
            truck.offer(0);
        }
        while(i < truck_weights.length){
            currentweight -= truck.poll();
            answer += 1;
            if(currentweight+ truck_weights[i]<=weight){
                truck.offer(truck_weights[i]);
                currentweight = currentweight +truck_weights[i];
                i= i+1;
            }
            else{
                truck.offer(0);
            }
        }
        return answer+bridge_length;
    }
}