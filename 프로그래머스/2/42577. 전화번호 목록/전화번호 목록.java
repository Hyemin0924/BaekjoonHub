import java.util.*;
class Solution {
    public boolean solution(String[] phone_book) {
        Map<String,Integer> num = new HashMap<>();
        
        for(int i =0;i<phone_book.length;i++){
            num.put(phone_book[i],1);
        }
        for(int i =0;i<phone_book.length;i++){
            String phonepart = "";
            for(int j = 0;j<phone_book[i].length()-1;j++){
                phonepart = phonepart + phone_book[i].charAt(j);
                if(num.getOrDefault(phonepart,0)==1){
                    return false;
                }
            }
        }
        return true;
    }
}