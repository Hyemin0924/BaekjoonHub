class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        
        for(int i =0;i<commands.length;i++){
            int[] sort = new int[commands[i][1]-commands[i][0]+1];
            for(int j =commands[i][0]-1;j<commands[i][1];j++){
                sort[j-commands[i][0]+1]=array[j];
            }
            for(int k = 0; k<sort.length-1;k++){
                for(int l =0;l<sort.length-1;l++){
                    if(sort[l]>sort[l+1]){
                        
                        int tmp = sort[l];
                        sort[l]= sort[l+1];
                        sort[l+1]= tmp;
                    }
                }
            }
            answer[i]= sort[commands[i][2]-1];
        }
        return answer;
    }
}