import java.util.*;
class Solution {
    public int solution(int[][] triangle) {
        List<Integer> dp = new ArrayList<>();
        for(int i =0;i<triangle.length;i++){
            List<Integer> dp1 = new ArrayList<>();
            for(int j = 0;j<triangle[i].length;j++){
                int max = 0;
                if(i == 0){
                    max = triangle[i][j];
                }
                else{
                    if(j>0){
                        
                        max = Math.max(max,dp.get(j-1)+triangle[i][j]);
                    }
                    if(j<triangle[i].length-1){
                        max = Math.max(max,dp.get(j)+triangle[i][j]);
                    }
                }
                dp1.add(max);
            }
            dp = dp1;
        }
        return Collections.max(dp);
    }
}