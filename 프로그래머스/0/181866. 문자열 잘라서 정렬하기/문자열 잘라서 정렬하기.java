import java.util.Arrays;
import java.util.ArrayList;

class Solution {
    public String[] solution(String myString) {
        // return Arrays.stream(myString.split("x")).sorted().toArray(String[]::new);
        String[] my_string = myString.split("x");
        ArrayList<String> arr_string = new ArrayList<>();
        for(int i = 0; i < my_string.length; i++) {
            if(!my_string[i].equals("")) {
                arr_string.add(my_string[i]);
            }
        }
        arr_string.sort(null);
        return arr_string.toArray(String[]::new);
    }
}