class Solution {
    public int[][] solution(int n) {
        int[][] answer = new int[n][n];
        int k = 0; // 우(0)하(1)좌(2)상(3) 시계방향으로 두고 무조건 k는 ++, k % 4로 처리
        int i = 1;
        int a = 0; 
        int b = 0; // a와 b로 현 위치를 표시
        
        answer[a][b] = i++;
        
        while(i <= n * n) {
            if(k % 4 == 0) {
                // 오른쪽
                if(b + 1 < n && answer[a][b+1] == 0) { 
                    // 오른쪽으로 더 갈 수 있다면 + 이미 가지 않은 칸이라면
                    answer[a][++b] = i;
                    i++;
                } else {
                    k++;
                }
            } else if(k % 4 == 1) {
                // 아래쪽
                if(a + 1 < n && answer[a + 1][b] == 0) {
                    answer[++a][b] = i;
                    i++;
                } else {
                    k++;
                }
            } else if(k % 4 == 2) {
                // 왼쪽
                if(b - 1 >= 0 && answer[a][b - 1] == 0) {
                    answer[a][--b] = i;
                    i++;
                } else {
                    k++;
                }
            } else {
                // 윗쪽
                if(a - 1 >= 0 && answer[a - 1][b] == 0) {
                    answer[--a][b] = i;
                    i++;
                } else {
                    k++;
                }
            }
        }
        
        
        return answer;
    }
}