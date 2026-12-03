import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int c = Integer.parseInt(br.readLine());
        for(int j = 0; j<c;j++){
            String s = br.readLine();
            int a = 0;
            int iswr = 0;
            for(int i = 0; i<s.length();i++){
                if(s.charAt(i)=='('){
                    a = a+1;
                }
                else if(s.charAt(i)==')'){
                    
                    a = a-1;
                    if(a < 0){
                        iswr = 1;
                    }
                }
            }
            if(iswr ==1){
                
                System.out.println("NO");
            }
            else if(a == 0){
                System.out.println("YES");
            }
        
            else{
                System.out.println("NO");
            }
        }
    }
        
}