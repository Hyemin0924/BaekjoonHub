import java.util.*;
class Solution {
    public int solution(int[] numbers, int target) {
        int answer = 0;
        List<Integer> a = new ArrayList<>();
        a.add(0);
        for(int i =0; i<numbers.length;i++){
            List<Integer> b = new ArrayList<>();
            for(int j = 0; j<a.size();j++){
                if(i==numbers.length-1){
                    if(a.get(j)-numbers[i]==target){
                        answer= answer+1;
                    }
                    if(a.get(j)+numbers[i]==target){
                        answer= answer+1;
                    }
                }
                else{
                    b.add(a.get(j)-numbers[i]);
                    b.add(a.get(j)+numbers[i]);
                }
            }
            a = b;
        }
            
        return answer;
    }
}