class Solution {
    public String[] solution(String my_string) {
        String[] answer = {};
        // 1. 앞 뒤 공백 trim으로 제거
        // 2. replace로 여러 공백을 하나의 공백으로 대체
        // 3. 공백을 기준으로 split
        return my_string.trim().replaceAll(" +", " ").split(" ");
    }
}