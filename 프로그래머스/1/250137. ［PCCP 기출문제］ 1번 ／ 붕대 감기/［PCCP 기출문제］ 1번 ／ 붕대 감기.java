import java.util.*;
class Solution {
    public int solution(int[] bandage, int health, int[][] attacks) {
        int answer = health;
        for(int i =0; i<attacks.length;i++){
            if(i==0){
                answer = Math.min(health, answer + ((attacks[i][0]-1)/bandage[0])*bandage[2] + (attacks[i][0]-1)*bandage[1]);
            }
            else{
                answer = Math.min(health, answer + ((attacks[i][0]-1-attacks[i-1][0])/bandage[0])*bandage[2] + (attacks[i][0]-1-attacks[i-1][0])*bandage[1]);
            }
            answer = answer - attacks[i][1];
            if(answer<=0){
                return -1;
            }
        }
        return answer;
        
    }
}