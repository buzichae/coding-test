class Solution {
    public int solution(String binomial) {
        int answer = 0;
        String[] arr_binomial = binomial.split(" ");
        int a = Integer.parseInt(arr_binomial[0]);
        int b = Integer.parseInt(arr_binomial[2]);
        switch(arr_binomial[1]) {
            case "+" : answer = a + b; break;
            case "-" : answer = a - b; break;
            case "*" : answer = a * b; break;
        }
        return answer;
    }
}