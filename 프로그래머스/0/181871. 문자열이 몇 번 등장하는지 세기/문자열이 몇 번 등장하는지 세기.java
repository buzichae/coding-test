class Solution {
    public int solution(String myString, String pat) {
        int answer = 0;
        for(int i = 0; i < myString.length(); i++) {
            if(isSame(myString, pat, i, 0)) answer++;
        }
        return answer;
    }
    
    public boolean isSame(String myString, String pat, int m, int p) {
        // pat 끝까지 비교를 했다면 모두 같다는 의미이기에 true 반환
        if(pat.length() <= p) {
            return true;
        }
        
        // myString 끝까지 비교를 했다면 아직 pat는 끝나지 않았음을 의미하기에 false 반환
        if(myString.length() <= m) {
            return false;
        }
        
        // 재귀 돌면서 같으면 다시 isSame을 검사, 다르다면 바로 false로 리턴
        if(myString.charAt(m) != pat.charAt(p)) {
            return false;
        }
    
        return isSame(myString, pat, m + 1, p + 1);
        
    }
}