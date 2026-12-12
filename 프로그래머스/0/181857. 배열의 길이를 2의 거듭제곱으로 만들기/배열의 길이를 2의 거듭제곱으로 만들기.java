import java.util.ArrayList;

class Solution {
    public int[] solution(int[] arr) {
        ArrayList<Integer> arrlist = new ArrayList<>();
        for(int a : arr) {
            arrlist.add(a);
        }
        
        while(!isPowerOfTwo(arrlist.size())) {
            arrlist.add(0);
        }
        
        return arrlist.stream().mapToInt(Integer::intValue).toArray();
    }
    
    public boolean isPowerOfTwo(int s) {
        // 2의 거듭제곱 확인 -> 거듭제곱이 경우 true, 아닌 경우 false
        while(s > 1) {
            if(s % 2 != 0) {
                return false;
            }
            s = s / 2;
        }
        
        return true;
    }
}