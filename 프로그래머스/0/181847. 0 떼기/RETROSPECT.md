# 회고

## 접근 방식
- 처음 떠올린 방법: 이전에 했던 방식인 for-each문을 사용하고 flag를 하나 심어 flag가 false고 0을 만났으면 continue, 그 외에는 answer += n으로 해결
- 최종 선택한 방법과 이유: 동일

## 막혔던 점
- 

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- string에는 숫자가 있고 그 중 가장 왼쪽에 있는 0만 제거해서 answer에 대입하는 것이 포인트
- 숫자는 자동으로 앞에 있는 0은 제거한다. 그래서 string -> int -> string으로 변환하면 자동으로 앞의 0이 사라짐
  ```
  return "" + Integer.parseInt(n_str);
  /// n_str을 Integer.parseInt()로 int형을 만들고 그 앞에 ""를 붙여 문자열로 변환한다.
  ```

## 다시 풀 때 기억할 것
-
