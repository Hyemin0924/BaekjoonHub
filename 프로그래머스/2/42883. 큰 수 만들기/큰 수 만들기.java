import java.util.*;
class Solution {
    public String solution(String number, int k) {
        StringBuilder answer = new StringBuilder();
        int a = k;
        int b =0;
        while(answer.length()<number.length() - k){
            int c = b;
            char max = '0';
            for(int i = b;i<b+a+1;i++){
                if(max < number.charAt(i)){
                    c = i;
                    max = number.charAt(i);
                    if(number.charAt(i)=='9'){
                        break;
                    }
                }
            }
            answer.append(number.charAt(c));
            a = a - c+b;
            b = c+1;
        }
            
        return answer.toString();
    }
}