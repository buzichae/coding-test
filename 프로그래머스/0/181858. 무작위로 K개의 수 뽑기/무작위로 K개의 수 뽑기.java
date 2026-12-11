import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Arrays;

class Solution {
    public int[] solution(int[] arr, int k) {
        // 결국 중복되는 값을 뺀다는 것 => 중복의 값을 허용하지 않는 set을 사용
        Set<Integer> setint = new LinkedHashSet<>();
        for(int i = 0; i < arr.length; i++) {
            if(setint.size() >= k) {
                break;
            } else {
                setint.add(arr[i]);
            }
        }
        
        int[] answer = new int[k];
        Arrays.fill(answer, -1);
        
        int m = 0;
        for(int a : setint.stream().mapToInt(Integer::intValue).toArray()){
            answer[m] = a;
            m++;
        }
        
        return answer;
    }
}