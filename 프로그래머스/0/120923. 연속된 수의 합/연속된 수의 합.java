class Solution {
    public int[] solution(int num, int total) {
        int[] answer = new int[num];
        int c = total / num;
        int cen = num % 2 == 0 ? num / 2 - 1 : num / 2;
        
        for(int i = 0; i < num; i++) {
            answer[i] = c - (cen - i);
        }
        
        return answer;
    }
}