import java.util.*;
class Solution {
    public int solution(int[][] maps) {
        Queue<int[]> q = new ArrayDeque<>();
        int[] dx = {1,-1,0,0};
        int[] dy = {0,0,1,-1};
        int[] s = {0,0};
        q.offer(s);
        int[][] dist = new int[maps.length][maps[0].length];
        dist[0][0]=1;
        while(q.size()>0){
            int[] node = q.poll();
            for(int i = 0; i<dx.length;i++){
                int nx = node[0]+dx[i];
                int ny = node[1]+dy[i];
                if(nx>=0 && nx<maps.length && ny>=0 && ny<maps[0].length&& dist[nx][ny]==0 && maps[nx][ny]==1){
                    dist[nx][ny]=dist[node[0]][node[1]]+1;
                    int[] n = {nx,ny};
                    q.offer(n);
                }
            }
        }
        if(dist[maps.length-1][maps[0].length-1]==0){
            return -1;
        }
        return dist[maps.length-1][maps[0].length-1];
    }
}