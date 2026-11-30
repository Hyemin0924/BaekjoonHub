class Solution {
    boolean solution(String s) {
        boolean answer = true;
        int r = 0;
        
        for(int i =0;i<s.length();i++){
            if(s.charAt(i)=='('){
                r = r+1;
            }
            if(s.charAt(i)==')'){
                if(r <=0){return false;}
                r = r-1;
            }
        }
        if(r!=0){
            return false;
        }
        return answer;
    }
}