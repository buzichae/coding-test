import java.util.ArrayList;

class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        ArrayList<Integer> al = new ArrayList<>();
        for(int a : arr) {
            if(!is_same(a, delete_list)) {
                al.add(a);
            }
        }

        return al.stream().mapToInt(Integer::intValue).toArray();
    }
    
    public boolean is_same(int a, int[] delete_list) {
        boolean flag = false;
        for(int i = 0; i < delete_list.length; i++) {
            if(a == delete_list[i]) {
                flag = true;
                break;
            }
        }
        
        return flag;
    }
}