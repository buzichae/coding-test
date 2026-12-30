class Solution {
    public int solution(String A, String B) {
        int answer = -1;
        if(A.equals(B)) {
            return 0;
        }
        for(int i = 0; i < A.length(); i++) {
            String ch = A.substring(A.length() - i - 1) + A.substring(0, A.length() - i - 1);
            System.out.print(ch);
            if(ch.equals(B)) {
                answer = i + 1;
                break;
            }
        }
        return answer;
    }
}