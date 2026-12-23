import java.lang.StringBuilder;

class Solution {
    public String solution(String a, String b) {
        StringBuilder sb = new StringBuilder();
        
        // a랑 b중에 아직 앞에 남아있는 것이 있다면 실행
        // boolean carry를 두어 넘김처리 한다.
        int ia = a.length() - 1;
        int ib = b.length() - 1;
        boolean carry = false;
        
        int re = 0;
        int na = 0;
        int nb = 0;
        
        while(ia >= 0 || ib >= 0 || carry) { 
            //a, b 중 남아있는게 있거나, carry가 true면 실행 
            na = ia >= 0 ? a.charAt(ia) - '0' : 0;
            nb = ib >= 0 ? b.charAt(ib) - '0' : 0;
            
            re = na + nb;
            
            if(carry) { // carry 있으면 1 더해주고 carry -> false
                re++;
                carry = false;
            }            
            if(re >= 10) { // re가 10보다 크면 carry -> true하고 1의 자리 값만 re에 남도록 
                carry = true;
                re %= 10;
            }            
            sb.append(re);
            
            ia--;
            ib--; // 인덱스 왼쪽으로 이동
        }
        
        return sb.reverse().toString();
    }
}