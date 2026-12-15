import java.util.Map;
import java.util.HashMap;

class Solution {
    public int solution(String[] strArr) {
        int answer = 0;
        Map<Integer, Integer> strMap = new HashMap<>();
        for(int i = 0; i < strArr.length; i++) {
            strMap.put(strArr[i].length(), strMap.getOrDefault(strArr[i].length(), 0) + 1);
        }
        
        return strMap.values().stream().max(Integer::compare).get();
    }
}