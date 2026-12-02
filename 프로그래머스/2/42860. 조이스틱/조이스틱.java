import java.util.*;
class Solution {
    public int solution(String name) {
        int answer = 0;
        int mi = name.length()-1;
        int n = name.length();
        int ca = 0;
        for(int i =0;i<name.length();i++){
            if(name.charAt(i)-'A'>13){
                answer += 26 - name.charAt(i)+'A';
                ca = 0;
            }
            else if(name.charAt(i)=='A'){
                mi = Math.min(mi, Math.max(0, i - ca - 1) * 2 + (n - i - 1));
                mi = Math.min(mi, (n - i - 1) * 2 + Math.max(0, i - ca - 1));
                ca = ca+1;
            }
            else{
                answer += name.charAt(i)-'A';
                ca = 0;
            }
        }
        
        return answer+mi;
    }
}