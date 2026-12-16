import java.util.Map;
import java.util.TreeMap;

class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        int answer = 0;
        Map<Integer, Integer> rank_num = new TreeMap<>();
        for(int i = 0; i < rank.length; i++) {
            if(attendance[i] == true) {
                rank_num.put(rank[i], i);
            }
        }
        
        int num = 0;
        int[] numArr = new int[3];
        for(int n : rank_num.values()) {
            if(num > 2) {
                break;
            } else {
                numArr[num] = n;
                num++;
            }
        }
        
        answer = numArr[0] * 10000 + numArr[1] * 100 + numArr[2];
        
        return answer;
    }
}