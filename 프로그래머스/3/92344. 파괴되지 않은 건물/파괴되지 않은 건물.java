import java.util.*;

class Solution {
    public int solution(int[][] board, int[][] skill) {
        int answer = 0;
        
        
        int n = board.length;
        int m = board[0].length;

        // 차분 배열
        int[][] diff = new int[n+1][m+1];
        
        for(int[] arr : skill) {
            int type = arr[0];
            int r1 = arr[1];
            int c1 = arr[2];
            int r2 = arr[3];
            int c2 = arr[4];
            int degree = arr[5];
            
            if(type == 1) {
                degree = -degree;
            }
            
            // 꼭짓점에 누적합 기록
            diff[r1][c1] += degree;
            diff[r1][c2+1] -= degree;
            diff[r2+1][c1] -= degree;
            diff[r2+1][c2+1] += degree;
            
        }
        
        // 가로 방향 누적합
        for(int i=0; i<board.length; i++) {
            for(int j=1; j<board[0].length; j++) {
                diff[i][j] += diff[i][j-1];
            }
        }

        // 세로 방향 누적합
        for(int j=0; j<board[0].length; j++) {
            for(int i=1; i<board.length; i++) {
                diff[i][j] += diff[i-1][j];
            }
        }
        
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(board[i][j] + diff[i][j] >= 1) answer++;
            }
        }
        
        return answer;
    }
}