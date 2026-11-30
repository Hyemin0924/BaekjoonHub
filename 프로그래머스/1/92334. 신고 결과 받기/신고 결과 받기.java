class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[][] whre = new int[id_list.length][id_list.length];
        int[] answer =new int[id_list.length];
        for(int i=0;i<report.length;i++){
            String[] part = report[i].split(" ");
            int a =0;
            int b =0;
            for(int j =0;j<id_list.length;j++){
                if(id_list[j].equals(part[1])){a = j;}
                if(id_list[j].equals(part[0])){b = j;}
            }
            whre[a][b]=1;
        }
        for(int i =0;i<id_list.length;i++){
            int count =0;
            for(int l =0;l<id_list.length;l++){
                count +=whre[i][l];
            }
            if(count>=k){
                for(int l =0;l<id_list.length;l++){
                    if(whre[i][l]==1){
                        answer[l]+=1;
                    }
                }
            }
        }
        return answer;
        
    }
}