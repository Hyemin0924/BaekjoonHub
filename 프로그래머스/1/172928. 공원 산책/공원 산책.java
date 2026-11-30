class Solution {
    public int[] solution(String[] park, String[] routes) {
        int[] answer = new int[2];
        int h = park.length;
        int w = park[0].length();
        for(int i=0;i<park.length;i++){
            for(int j =0;j<park[0].length();j++){
                if(park[i].charAt(j)=='S'){
                    answer[0]=i;
                    answer[1]=j;
                }
            }
        }
        for(int i = 0;i<routes.length;i++){
            String[] part = routes[i].split(" ");
            int dist = Integer.parseInt(part[1]);
            if(part[0].equals("E")){
                if(answer[1]+dist<w){
                    int a =0;
                    for(int j =0;j<=dist;j++){
                        if(park[answer[0]].charAt(answer[1]+j)=='X'){
                            a =1;
                        }
                    }
                    if(a==0){
                        answer[1] +=dist;
                        
                    }
                }
            }
            else if(part[0].equals("S")){
                if(answer[0]+dist<h){
                    int a = 0;
                    for(int j =0;j<=dist;j++){
                        if(park[answer[0]+j].charAt(answer[1])=='X'){
                            a =1;    
                        }
                        
                    }
                    if(a==0){
                        answer[0] +=dist;
                    }
                }
            }
            else if(part[0].equals("N")){
                if(answer[0]-dist>=0){
                    int a = 0;
                    for(int j =0;j<=dist;j++){
                        if(park[answer[0]-j].charAt(answer[1])=='X'){
                            a=1;
                        }
                        
                    }
                    if(a==0){
                        answer[0] -=dist;
                    }
                }
            }
            else if(part[0].equals("W")){
                if(answer[1]-dist>=0){
                    int a =0;
                    for(int j =0;j<=dist;j++){
                        if(park[answer[0]].charAt(answer[1]-j)=='X'){
                            a =1;
                        }
                    }
                    if(a ==0){
                        answer[1] -=dist;
                    }
                }
            }
        }
        return answer;
        
    }
}