import java.util.*;

class Solution {
    public int[] solution(String[] gems) {
        int[] answer = new int[2];
        
        HashMap<String, Integer> gemsMap = new HashMap<>();
        
        for(String gem : gems) {
            //gemsMap.put(gem,  gemsMap.getOrDefault(gem, 0) + 1);
            gemsMap.put(gem, 0);
        }
        
        
        int total = gemsMap.size();
        
        gemsMap.clear();
        
        
        int start = 0;
        int minLen = Integer.MAX_VALUE;
        
        for(int end=0; end<gems.length; end++) {
            
            String curGem = gems[end];
            
            gemsMap.put(curGem, gemsMap.getOrDefault(curGem, 0) + 1);
            
            // 모든 종류를 포함하는 경우
            while(total == gemsMap.size()) {
                int len = end - start + 1;
                
                if(minLen > len) {
                    minLen = len;
                    answer[0] = start+1;
                    answer[1] = end+1;
                }
                
                // 맨 왼쪽 보석 제거
                String leftGem = gems[start];
                
                int cnt = gemsMap.get(leftGem) - 1;
                
                if(cnt == 0) gemsMap.remove(leftGem);
                else gemsMap.put(leftGem, cnt);
                
                start++;
            }
            
        }
        
        return answer;
    }
}