import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = -1;
        
        Stack<Integer> stack = new Stack<>();
        
        for(int i=0; i<s.length(); i++) {
            int tmp = s.charAt(i) - '0';
            
            if(stack.isEmpty()) stack.push(tmp);
            else {
                if(stack.peek() == tmp) {
                    stack.pop();
                }
                else {
                    stack.push(tmp);
                }
            }
            
        }
        
        if(stack.isEmpty()) answer = 1;
        else answer = 0;

        return answer;
    }
}