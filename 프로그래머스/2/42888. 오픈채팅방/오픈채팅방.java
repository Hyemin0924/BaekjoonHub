import java.util.*;
class Solution {
    public String[] solution(String[] record) {
        List<String[]> ans = new ArrayList<>();
        Map<String,String> name = new HashMap<>();
        for(int i =0;i<record.length;i++){
            String[] part = record[i].split(" ");
            if(part[0].equals("Enter") || part[0].equals("Leave")){
                String[] s = {part[0],part[1]};
                ans.add(s);
            }
            if(!part[0].equals("Leave")){
                
                name.put(part[1],part[2]);
            }
        }
        String[] answer = new String[ans.size()];
        for(int i = 0;i<ans.size();i++){
            String[] s = ans.get(i);
            answer[i] = name.get(s[1]);
            if(s[0].equals("Enter")){
               answer[i]+="님이 들어왔습니다."; 
            }
            if(s[0].equals("Leave")){
               answer[i]+="님이 나갔습니다."; 
            }
        }
        return answer;
    }
}