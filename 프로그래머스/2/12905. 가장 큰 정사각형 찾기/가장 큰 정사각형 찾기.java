import java.util.*;

class Solution {
    public int solution(int [][]board) {
        int answer = 0;
        
        boolean[][] v = new boolean[board.length][board[0].length];
        
        for(int i=1; i<board.length; i++) {
            for(int j=1; j<board[i].length; j++) {
                if(board[i][j] == 1) {
                    
                    if(board[i-1][j-1] >= 1 && board[i][j-1] >= 1 && board[i-1][j] >= 1) {
                        board[i][j] = Math.min(board[i-1][j-1], Math.min(board[i][j-1], board[i-1][j])) + 1;
                        
                    }
                    
                }
            }
        }
        
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board[i].length; j++) {
                answer = Math.max(board[i][j], answer);
            }
        }

        return answer * answer;
    }
}