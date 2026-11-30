import java.util.*;
class Solution {
    public int solution(String s) {
        int answer = 0;
        Map<String,Integer> stoi = new HashMap<>();
        
        stoi.put("zero",0);
        stoi.put("one",1);
        stoi.put("two",2);
        stoi.put("three",3);
        stoi.put("four",4);
        stoi.put("five",5);
        stoi.put("six",6);
        stoi.put("seven",7);
        stoi.put("eight",8);
        stoi.put("nine",9);
        String st = "";
        for(int i =0; i<s.length();i++){
            st = st + s.charAt(i);
            if(stoi.getOrDefault(st,10)!=10){
                answer = answer*10 +stoi.getOrDefault(st,10);
                st = "";
            }
            for(int j =0; j<10;j++){
                if(s.charAt(i)-'0'==j){
                    answer = answer*10 +j;
                    st = "";
                }
            }
        }
        return answer;
        
    }
}