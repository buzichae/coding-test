class Solution {
    public String solution(String n_str) {
        String answer = "";
        boolean flag = false;
        for(char n : n_str.toCharArray()) {
            if(flag == false && n == '0') {
                continue;
            } else {
                flag = true;
                answer += n;
            }
        }
        return answer;
    }
}