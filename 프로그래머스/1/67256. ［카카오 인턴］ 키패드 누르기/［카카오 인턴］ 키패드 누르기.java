class Solution {
    public String solution(int[] numbers, String hand) {
        String answer = "";
        int l = 10;
        int r = 12;
        
        for(int i =0; i<numbers.length;i++){
            if(l == 0){l=11;}
            if(r == 0){r=11;}
            if(numbers[i]==1 ||numbers[i]==4||numbers[i]==7){
                answer = answer + "L";
                l = numbers[i];
            }
            else if(numbers[i]==3 ||numbers[i]==6||numbers[i]==9){
                answer = answer + "R";
                r = numbers[i];
            }
            else{
                int lenr = 0;
                int lenl = 0;
                int mx = (numbers[i]-1)%3;
                int my = (numbers[i]-1)/3;
                if(numbers[i]==0){
                    mx = 1;
                    my = 3;
                }
                lenr = Math.abs((r-1) %3 -mx) +Math.abs((r-1) /3 -my);
                lenl = Math.abs((l-1) %3 -mx) +Math.abs((l-1) /3 -my);
                if(lenr>lenl){
                    l = numbers[i];
                    answer = answer + "L";
                }
                
                else if(lenr<lenl){
                    r = numbers[i];
                    answer = answer + "R";
                }
                else{
                    if(hand.equals("right")){
                        r = numbers[i];
                        answer = answer + "R";
                    }
                    else{
                        l = numbers[i];
                        answer = answer + "L";
                    }
                }
                
            }
        }
        return answer;
    }
}