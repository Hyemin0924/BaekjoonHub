import java.util.*;
class Solution {
    public int solution(String[][] clothes) {
        int answer = 0;
        Map<String,Integer> m = new HashMap<>();
        
        for(int i =0;i<clothes.length;i++){
            m.put(clothes[i][1],m.getOrDefault(clothes[i][1],0)+1);
        }
        for(int x:m.values()){
            answer = answer + answer * x;
            answer = answer + x;
        }
        return answer;
    }
}