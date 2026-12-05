class Solution {
    public long solution(int n, int[] times) {
        long answer = 0;
        int m = 0;
        for(int i =0;i<times.length;i++){
            m = Math.max(m,times[i]);
        }
        long left = 1;
        long right = (long)m*n;
        long mid = (left +right) /2;
        while(left <= right){
            
            long nn = 0;
            mid = (left +right) /2;
            for(int i = 0;i<times.length;i++){
                if(nn<=n){
                    nn = nn + mid/times[i];
                } 
                else{
                    nn = n+1;
                    break;
                }
            }
            if(nn<n){
                left = mid+1;
            }
            else{
                answer = mid;
                right = mid-1;
            }
            
        }
        return answer;
    }
}