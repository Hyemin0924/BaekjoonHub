import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        
        Map<String,Integer> in = new HashMap<>();
        Map<String,Integer> times = new HashMap<>();
        Map<String,Integer> ishere = new TreeMap<>();
        for(int i = 0; i<records.length;i++){
            String[] part = records[i].split(" ");
            String[] time = part[0].split(":");
            int t = (60*Integer.parseInt(time[0]))+Integer.parseInt(time[1]);
            if(part[2].equals("IN")){
                in.put(part[1],t);
                ishere.put(part[1],1);
            }
            else if(part[2].equals("OUT")){
                times.put(part[1],times.getOrDefault(part[1],0)+t-in.get(part[1]));
                ishere.put(part[1],0);
            }
        }
        
        int[] howlong = new int[ishere.size()];
        int[] answer = new int[ishere.size()];
        int ind  = 0;
        for(String x:ishere.keySet()){
            if(ishere.get(x)==1){
                howlong[ind]= times.getOrDefault(x,0)+ 23*60 +59 - in.get(x);
            }
            else{
                howlong[ind]=times.get(x);
            }
            ind = ind+1;
        }
        for(int j = 0;j<answer.length;j++){
            answer[j]+=fees[1];
            if(howlong[j]>fees[0]){
                answer[j] += ((howlong[j]-fees[0]-1)/fees[2]+1)*fees[3];
            }
            
        }
        return answer;
    }
}