class Solution {
    boolean solution(String s) {
        boolean answer = true;
        int r = 0;
        int o = 0;
        int c = 0;
        
        for(int i =0;i<s.length();i++){
            if(s.charAt(i)=='('){
                r = r+1;
                o = o+1;
            }
            if(s.charAt(i)==')'){
                if(r <=0){return false;}
                r = r-1;
                c = c+1;
            }
        }
        if(o!=c){
            return false;
        }
        return answer;
    }
}