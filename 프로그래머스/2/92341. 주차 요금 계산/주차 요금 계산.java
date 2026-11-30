import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        Map<String,Integer> inTime= new HashMap<>();
        Map<String,Integer> total= new TreeMap<>();
        for(int i =0; i < records.length;i++){
            String[] Part = records[i].split(" ");
            String time = Part[0];
            String car = Part[1];
            String[] times = time.split(":");
            if(Part[2].equals("IN")){
                inTime.put(car,60*Integer.parseInt(times[0])+Integer.parseInt(times[1]));
            }
            else{
                total.put(car,total.getOrDefault(car,0)+60*Integer.parseInt(times[0])+Integer.parseInt(times[1])-inTime.get(car));
                inTime.remove(car);
            }
        }
        
        for (String i : inTime.keySet()){
            total.put(i, total.getOrDefault(i,0)+ 23*60 +59 - inTime.get(i));
        }
        int[] answer = new int[total.size()];
        int index = 0;
        
        for (int i : total.values()){
            if(i<=fees[0]){answer[index]=fees[1];}
            else if(((i-fees[0])%fees[2]==0)){
                answer[index]=fees[1] + (((i-fees[0])/fees[2]) * fees[3]);
            }
            else{
                answer[index]=fees[1] + (((i-fees[0])/fees[2]+1) * fees[3]);
            }
            index = index+1;
        }
        return answer;
    }
}