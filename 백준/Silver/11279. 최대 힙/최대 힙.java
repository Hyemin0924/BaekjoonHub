import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i = 0; i<n;i++){
            int a = Integer.parseInt(br.readLine());
            if(a==0){
                if(pq.size()<=0){
                    sb.append(0);
                    sb.append("\n");
                }
                else{
                    sb.append(pq.poll());
                    sb.append("\n");
                }
            }
            else{
                pq.offer(a);
            }
        }
        System.out.print(sb);
    }
}