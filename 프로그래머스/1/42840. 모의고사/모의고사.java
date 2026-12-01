import java.util.*;
class Solution {
    public int[] solution(int[] answers) {
        int[][] sol = {{1,2,3,4,5},{2,1,2,3,2,4,2,5},{3,3,1,1,2,2,4,4,5,5}};
        int[] point = new int[3];
        
        for(int i =0;i<answers.length;i++){
            for(int j =0;j<sol.length;j++){
                if(answers[i]==sol[j][i%(sol[j].length)]){
                    point[j] +=1;
                }
            }
        }
        List<Integer> maxpoint = new ArrayList<>();
        int m = Math.max(point[0],point[1]);
        m = Math.max(m,point[2]);
        for(int i =0;i<point.length;i++){
            if(m==point[i]){
                maxpoint.add(i+1);}
        }
        int[] answer = new int[maxpoint.size()];
        for(int i = 0;i<maxpoint.size();i++){
            answer[i]=maxpoint.get(i);
        }
        
        return answer;
        
    }
}