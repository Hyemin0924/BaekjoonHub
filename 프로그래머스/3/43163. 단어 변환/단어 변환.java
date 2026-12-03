import java.util.*;

class Solution {
    public int solution(String begin, String target, String[] words) {
        int answer = 0;
        int[] isused = new int[words.length];
        List<String> wo = new ArrayList<>();
        wo.add(begin);
        while(wo.size() >0){
            List<String> next = new ArrayList<>();
            answer +=1;
            for(int i=0; i<wo.size();i++){
                for(int j=0;j<words.length;j++){
                    if(isused[j]==0){
                        int howdiff = 0;
                        for(int k = 0;k<words[j].length();k++){
                            if(words[j].charAt(k)!=wo.get(i).charAt(k)){
                                howdiff +=1;
                            }
                        }
                        if(howdiff ==1){
                            if(words[j].equals(target)){
                                return answer;
                            }
                            isused[j]=1;
                            next.add(words[j]);
                        }
                    }
                }
            }
            wo = next;
        }
        
        return 0;
    }
}