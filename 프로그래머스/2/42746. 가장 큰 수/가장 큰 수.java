import java.util.*;
class Solution {
    public String solution(int[] numbers) {
        StringBuilder answer = new StringBuilder();
        String [] sort = new String[numbers.length];
        for(int i = 0;i<numbers.length;i++){
            sort[i]= "" + numbers[i];
        }
        Arrays.sort(sort,(a,b)-> (b+a).compareTo(a+b));
        if (sort[0].equals("0")) {
            return "0";
        }
        for(int i =0;i<sort.length;i++){
            answer.append(sort[i]);
        }
        return answer.toString();
    }
}