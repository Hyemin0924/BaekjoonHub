class Solution {
    public String solution(String new_id) {
        String answer = "";
        int isdot = 0;
        for(int i =0;i<new_id.length();i++){
            if(new_id.charAt(i)>='A' && new_id.charAt(i)<= 'Z'){
                answer = answer + (char)(new_id.charAt(i) - 'A' +'a');
                isdot =0;
            }
            else if(new_id.charAt(i)>='a' && new_id.charAt(i)<='z'){
                answer = answer + new_id.charAt(i);
                isdot = 0;
            }
            else if(new_id.charAt(i)>='0' && new_id.charAt(i)<='9'){
                answer = answer + new_id.charAt(i);
                isdot = 0;
            }
            else if(new_id.charAt(i)=='-' || new_id.charAt(i)=='_'){
                answer = answer + new_id.charAt(i);
                isdot = 0;
            }
            else if(new_id.charAt(i)=='.'){
                if(isdot == 0 && answer.length() != 0){
                    answer = answer + new_id.charAt(i);
                }
                isdot =1;
            }
        }
        if(answer.length()>0){
            if(answer.charAt(answer.length()-1)=='.'){
                String realanswer ="";
                for(int i =0;i<answer.length()-1;i++){
                    realanswer += answer.charAt(i);
                }
                answer = realanswer;
            }
        }
        if(answer.length()>15){
            String realanswer ="";
            for(int i =0;i<15;i++){
                if(i!=14 || answer.charAt(i)!='.'){
                    realanswer += answer.charAt(i);
                    
                }
            }
            answer = realanswer;
        }
        if(answer.length()<3){
            int a = answer.length();
            for(int i =0;i<3-a;i++){
                if(answer.length()==0){
                    answer = answer +"a";
                }
                else{
                    answer = answer+answer.charAt(answer.length()-1);
                }
            }
        }
        return answer;
    }
}