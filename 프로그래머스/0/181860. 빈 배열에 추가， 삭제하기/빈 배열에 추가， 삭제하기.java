import java.util.ArrayList;
import java.util.Collections;

class Solution {
    public int[] solution(int[] arr, boolean[] flag) {
        ArrayList<Integer> arrlist = new ArrayList<>();
        String intarr = "";
        for(int i = 0; i < arr.length; i++) {
            if(flag[i]) {
                arrlist.addAll(Collections.nCopies(arr[i] * 2, arr[i]));
            } else {
               arrlist.subList(arrlist.size() - arr[i], arrlist.size()).clear();
            }
        }
        
        return arrlist.stream().mapToInt(Integer::intValue).toArray();
    }
}