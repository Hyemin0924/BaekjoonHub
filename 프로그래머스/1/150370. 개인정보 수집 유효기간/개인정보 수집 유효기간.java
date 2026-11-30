import java.util.*;
class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        List<Integer> answer = new ArrayList<>();
        for(int i=0;i<privacies.length;i++){
            String[] part = privacies[i].split(" ");
            String[] time = part[0].split("\\.");
            Integer y = Integer.parseInt(time[0]);
            Integer m = Integer.parseInt(time[1]);
            Integer d = Integer.parseInt(time[2]);
            for(int j=0;j<terms.length;j++){
                String tpart[] = terms[j].split(" ");
                if(part[1].equals(tpart[0])){
                    Integer plusm = Integer.parseInt(tpart[1]);
                    y = y+(m+plusm-1)/12;
                    m = (m+plusm-1)%12+1;
                }
            }
            String[] todaypart = today.split("\\.");
            if(Integer.parseInt(todaypart[0])>y){
                answer.add(i+1);
            }
            else if(Integer.parseInt(todaypart[0])==y){
                if(Integer.parseInt(todaypart[1])>m){
                    answer.add(i+1);
                }
                else if(Integer.parseInt(todaypart[1])==m){
                    if(Integer.parseInt(todaypart[2])>=d){
                        answer.add(i+1);
                    }
                    
                }
                
            }
            
        }
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}