import java.util.*;
class Solution {
    public String[] solution(String[] players, String[] callings) {
        String[] answer = new String[players.length];
        Map<String,Integer> m = new HashMap<>();
        for(int i =0;i<players.length;i++){
            answer[i]=players[i];
            m.put(players[i],i);
        }
        
        for(int i =0;i<callings.length;i++){
            int rank = m.get(callings[i]);
            m.put(callings[i],m.get(callings[i])-1);
            m.put(answer[rank-1],m.get(answer[rank-1])+1);
            answer[rank]=answer[rank-1];
            answer[rank-1]= callings[i];
        }
        return answer;
        
    }
}