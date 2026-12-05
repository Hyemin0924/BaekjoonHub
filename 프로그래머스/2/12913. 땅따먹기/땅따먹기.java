import java.util.*;
class Solution {
    int solution(int[][] land) {
        int answer = 0;
        int[] dp = new int[land[0].length];
        for(int i =0;i<land.length;i++){
            int[] dp1 = new int[land[0].length];
            for(int j = 0;j<land[0].length;j++){
                int max = 0;
                for(int k = 0;k<land[0].length;k++){
                    if(j!=k){
                        max= Math.max(max,dp[k]+land[i][j]);
                        
                    }
                }
                dp1[j]= max;
            }
            dp = dp1;
        }
        for(int i=0; i<dp.length;i++){
            answer = Math.max(answer,dp[i]);
        }
        return answer;
    }
}