import java.util.*;

class Solution {
    
    int answer = 1;
    
    public int solution(String s) {
        
        for(int i=0; i< s.length(); i++) {
            
            int l=i;
            int r=i;
            
            // 홀수 길이 검사
            while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                answer = Math.max(answer, r-l+1);
                l--;
                r++;
            }
            
            // 짝수 길이 검사
            
            l=i;
            r=i+1;
            while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                answer = Math.max(answer, r-l+1);
                l--;
                r++;
            }
                
            
        }
        
        
        return answer;
    }
    
}