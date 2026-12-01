class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        int i = 3;
        int j = 3;
        while(i+j-2<=2500 ){
            while(j<=i){
                if((i*2)+(j*2)-4==brown && (i-2)*(j-2)==yellow){
                    answer[0] = i;
                    answer[1] = j;
                    return answer;                
                }
                j++;
            }
            i++;
            j=3;
        }
        return answer;
    }
}