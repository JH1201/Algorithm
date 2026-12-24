import java.util.*;

class Solution {
    public int solution(int n) {
        int answer = 0;

        answer = findNextNum(n);
        
        return answer;
    }
    
    public int findNextNum(int num) {
        int res = 0;
        
        int tmp = num + 1;
        int numOneCnt = cntOne(num);
        while(true) {
            if(numOneCnt == cntOne(tmp)) {
                res = tmp;
                break;
            }
            tmp++;
        }
        
        return res;
    }
    
    public int cntOne(int num) {
        int res = 0;
        
        while(num > 0) {
            if(num%2 == 1) {
                res++;
            }
            num = num /2;
        }
        
        return res;
    }
}