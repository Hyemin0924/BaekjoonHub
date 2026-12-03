import java.util.*;
class Solution {
    public int[] solution(String s) {
        Map<String,Integer> m = new HashMap<>();
        String str = "";
        int c = 1;
        for(int i =2;i<s.length()-2;i++){
            if(s.charAt(i)=='{'){
                c +=1;
            }
            else if(s.charAt(i)!='}'&&s.charAt(i)!=','){
                str = str+ s.charAt(i);
                if(s.charAt(i+1)==','||s.charAt(i+1)=='}'){
                    m.put(str,m.getOrDefault(str,0)+1);
                    str = "";
                }
            }
        }
        
        int[] answer = new int[c];
        for(String x : m.keySet()){
            answer[c-m.get(x)] = Integer.parseInt(x);
        }
        return answer;
    }
}