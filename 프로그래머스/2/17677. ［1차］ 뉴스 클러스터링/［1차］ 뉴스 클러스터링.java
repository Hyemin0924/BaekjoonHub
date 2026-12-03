import java.util.*;
class Solution {
    public int solution(String str1, String str2) {
        int only = 0;
        int both = 0;int answer =0;
        String str1l = str1.toLowerCase();
        String str2l = str2.toLowerCase();
        List<String> partstr1 = new ArrayList<>();
        List<String> partstr2 = new ArrayList<>();
        for(int i = 0;i<str1l.length()-1;i++){
            String s = "";
            if(str1l.charAt(i)>='a' && str1l.charAt(i)<='z'){
                if(str1l.charAt(i+1)>='a' && str1l.charAt(i+1)<='z'){
                    s+=str1l.charAt(i);
                    s+=str1l.charAt(i+1);
                    partstr1.add(s);
                    
                }
            }
        }
        for(int i = 0;i<str2l.length()-1;i++){
            String s = "";
            if(str2l.charAt(i)>='a' && str2l.charAt(i)<='z'){
                if(str2l.charAt(i+1)>='a' && str2l.charAt(i+1)<='z'){
                    s += (str2l.charAt(i));
                    s += (str2l.charAt(i+1));
                    partstr2.add(s);
                }
            }
        }
        
        only = partstr1.size() + partstr2.size();
        for(int i =0; i<partstr1.size();i++){
            for(int j = 0;j<partstr2.size();j++){
                if(partstr1.get(i).equals(partstr2.get(j))){
                    both +=1;
                    partstr2.remove(j);
                    break;
                }
            }
        }
        
                    
        if(only-both >0){
            answer = ((65536 * both)/(only-both));
            
        }
        else{answer = 65536;}
        return answer;
    }
}