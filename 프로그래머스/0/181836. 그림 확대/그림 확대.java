import java.util.ArrayList;

class Solution {
    public String[] solution(String[] picture, int k) {
        ArrayList<String> answer_list = new ArrayList<>();
        String one_string = "";
        
        for(int i = 0; i < picture.length; i++) {
            one_string = "";
            for(char c : picture[i].toCharArray()) {
                one_string += String.valueOf(c).repeat(k);
            }
            
            for(int m = 0; m < k; m++) {
                answer_list.add(one_string);
            }
        }
        
        return answer_list.toArray(new String[0]);
    }
}