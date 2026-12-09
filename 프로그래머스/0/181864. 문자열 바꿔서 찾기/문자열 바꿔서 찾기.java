class Solution {
    public int solution(String myString, String pat) {
        int answer = 0;
        String switch_string = myString.replaceAll("A", "C");
        switch_string = switch_string.replaceAll("B", "A");
        switch_string = switch_string.replaceAll("C", "B");
        
        if(switch_string.contains(pat)) {
            answer = 1;
        }
        return answer;
    }
}