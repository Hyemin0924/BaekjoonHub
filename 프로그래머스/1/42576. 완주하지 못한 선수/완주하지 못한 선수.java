import java.util.*;
class Solution {
    public String solution(String[] participant, String[] completion) {
        Map<String,Integer> com = new HashMap<>();
        
        for(int i =0; i<completion.length;i++){
            com.put(completion[i],com.getOrDefault(completion[i],0)+1);
        }
        for(int i =0; i<participant.length;i++){
            if(com.getOrDefault(participant[i],0)==0){
                return participant[i];
            }
            else{
                com.put(participant[i],com.getOrDefault(participant[i],0)-1);
            }
        }
        return " ";
    }
}