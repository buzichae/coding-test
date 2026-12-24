class Solution {
    public int solution(String my_string, String target) {
        int answer = 0;
        return my_string.contains(target) == true ? 1 : 0;
    }
}