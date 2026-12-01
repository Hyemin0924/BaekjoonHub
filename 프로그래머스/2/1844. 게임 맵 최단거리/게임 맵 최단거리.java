import java.util.*;
class Solution {
    public int solution(int[][] maps) {
        int answer = 1;
        int[][] isvis = new int[maps.length][maps[0].length];
        List<int[]> vis = new ArrayList<>();
        int[] avis = {0,0};
        isvis[0][0]=1;
        vis.add(avis);
        while(vis.size()>0){
            answer = answer +1;
            List<int[]> next = new ArrayList<>();
            for(int i =0;i<vis.size();i++){
                int[] a = vis.get(i);
                if(a[0]!=0){
                    if(maps[a[0]-1][a[1]]==1 && isvis[a[0]-1][a[1]] !=1){
                        if((a[0]-1)==maps.length-1 && (a[1]==maps[0].length-1)){return answer;}
                        int[] nvis = {a[0]-1,a[1]};
                        next.add(nvis);
                        isvis[a[0]-1][a[1]] =1;
                    }
                }
                if(a[0]!=maps.length-1){
                    if(maps[a[0]+1][a[1]]==1 && isvis[a[0]+1][a[1]] !=1){
                        if((a[0]+1)==maps.length-1 && (a[1]==maps[0].length-1)){return answer;}
                        int[] nvis = {a[0]+1,a[1]};
                        next.add(nvis);
                        
                        isvis[a[0]+1][a[1]] =1;
                        
                    }
                }
                if(a[1]!=0){
                    if(maps[a[0]][a[1]-1]==1 && isvis[a[0]][a[1]-1] !=1){
                        if((a[0])==maps.length-1 && (a[1]-1==maps[0].length-1)){return answer;}
                        int[] nvis = {a[0],a[1]-1};
                        next.add(nvis);
                        
                        isvis[a[0]][a[1]-1] =1;
                    }
                }
                if(a[1]!=maps[0].length-1){
                    if(maps[a[0]][a[1]+1]==1 && isvis[a[0]][a[1]+1] !=1){
                        if((a[0])==maps.length-1 && (a[1]+1==maps[0].length-1)){return answer;}
                        int[] nvis = {a[0],a[1]+1};
                        next.add(nvis);
                        
                        isvis[a[0]][a[1]+1] =1;
                    }
                }
                
            }
            vis = next;
        }
        return -1;
    }
}