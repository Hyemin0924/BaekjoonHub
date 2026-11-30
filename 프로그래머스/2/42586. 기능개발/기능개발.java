import java.util.*;
class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] time = new int[progresses.length];
        for(int i =0;i<progresses.length;i++){
            time[i]=(99-progresses[i])/(speeds[i])+1;
        }
        int p =0;
        List<Integer> a = new ArrayList<>();
        while(p<progresses.length){
            int i = 0;
            while(p+i<progresses.length && time[p]>=time[p+i]){
                i +=1;
            }
            p+=i;
            a.add(i);
        }
        int[] answer = a.stream().mapToInt(Integer::intValue).toArray();
        return answer;
    }
}