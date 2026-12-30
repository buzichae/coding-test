import java.util.*;

class Solution {
    public int solution(String[] babbling) {
        int answer = 0;
        ArrayList<String> can_speak = new ArrayList<>(List.of("aya", "ye", "woo", "ma"));
        
        for(int i = 0; i < babbling.length; i++) {
            String word = babbling[i];
            for(int j = 0; j < can_speak.size(); j++) {
                word = word.replace(can_speak.get(j), " ");
            }
            if(word.trim().equals("")) {
                answer++;
            }
        }
        return answer;
    }
}