import java.util.ArrayList;

class Solution {
    public int[] solution(int[] arr) {
        ArrayList<Integer> arrlist = new ArrayList<>();
        for(int a : arr) {
            for(int i = 0; i < a; i++) {
                arrlist.add(a);                
            }
        }
        return arrlist.stream().mapToInt(Integer::intValue).toArray();
    }
}