class Solution {
    public int[] solution(String myString) {
        String[] my_String = myString.split("x", -1);
        int[] answer = new int[my_String.length];
        for(int i = 0; i < my_String.length; i++) {
            answer[i] = my_String[i].length();
        }
        return answer;
    }
}