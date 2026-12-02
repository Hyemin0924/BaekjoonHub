import java.util.*;
class Solution {
    public int distance(String[] maps, char S, char E){
        int dist = 0;
        int[] loc = new int[2];
        while(maps[loc[0]].charAt(loc[1])!=S){
            if(loc[1]<maps[0].length()-1){
                loc[1] +=1; 
            }
            else{
                loc[0] +=1;
                loc[1]=0;
            }
        }
        int[][] isvisit = new int[maps.length][maps[0].length()];
        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};
        List<int[]> mustvis = new ArrayList<>();
        isvisit[loc[0]][loc[1]]=1;
        mustvis.add(loc);
        while(mustvis.size()>0){
            List<int[]> next = new ArrayList<>();
            dist = dist +1;
            for(int i =0;i<mustvis.size();i++){
                loc = mustvis.get(i);
                for(int j =0;j<4;j++){
                    int x = loc[0] + dx[j];
                    int y = loc[1] + dy[j];
                    if(x>=0&& x < maps.length && y >=0 && y <maps[0].length()){
                        if(maps[x].charAt(y)==E){
                            return dist;
                        }
                        else if(maps[x].charAt(y)!='X' && isvisit[x][y]!=1){
                            isvisit[x][y]=1;
                            int[] a = {x,y};
                            next.add(a);
                        }
                        
                    }
                    
                }
            }
            mustvis = next;
        }
        return 0;
    }
    public int solution(String[] maps) {
        int answer = 0;
        int disl =distance(maps,'S','L');
        int disE =distance(maps,'L','E');
        if(disl==0||disE ==0){
            return -1;
        }
        else {
            answer = disl +disE;
        }
        
        return answer;
    }
}