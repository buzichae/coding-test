class Solution {
    public String[] solution(String my_str, int n) {
        int size = (my_str.length() + n - 1) / n;
        String[] answer = new String[size];
        for(int i = 0; i < size; i++) {
            answer[i] = my_str.substring(n * i, Math.min(n * i + n, my_str.length()));
        }
        return answer;
    }
}