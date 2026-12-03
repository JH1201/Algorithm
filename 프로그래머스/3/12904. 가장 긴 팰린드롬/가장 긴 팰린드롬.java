import java.util.*;

class Solution {
    
    int answer = 1;
    
    public int solution(String s) {
        
        /*
        // 시간 초과 발생
        for(int i=0; i<s.length()-1; i++) {
            dfs(i, i+1, s);
        }
        */
        
        for(int i=0; i<s.length(); i++) {
            int left = i;
            int right = i;
            
            // 홀수 길이
            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                answer = Math.max(answer, right-left+1);
                left--;
                right++;
            }
            
            left = i;
            right = i+1;
            
            // 짝수 길이
            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                answer = Math.max(answer, right-left+1);
                left--;
                right++;
            }
            
        }

        return answer;
    }
    
    /*
    // 시간 초과 발생
    public void dfs(int start, int end, String s) {
        if(end == s.length()) return;
        
        String subS = s.substring(start, end+1);
        
        StringBuffer str = new StringBuffer(subS);
        String reverseSubS = str.reverse().toString();
        
        if(subS.equals(reverseSubS)) {
            if(answer < subS.length()) {
                answer = subS.length();
            }
        }
        
        dfs(start, end+1, s);
        
    }
    */
}