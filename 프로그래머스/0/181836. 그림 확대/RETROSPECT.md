# 회고

## 접근 방식
- 처음 떠올린 방법: picture 배열을 하나씩 접근하고 for-each문으로 문자열의 값을 하나씩 뺀 후 repeat(k)로 k배 늘림 -> for문으로 정답 배열에 k번 추가
- 최종 선택한 방법과 이유: 우선 문자열은 for-each문 사용 불가 (for-each는 배열에서 주로 사용한다.) => `for(char c : picture[i].toCharArray())`로 char형으로 변환하여 접근

## 막혔던 점
- string은 배열이 아니니까 for-each를 사용하지 못했던 점 => .toCharArray()로 해결 -> one_string에 추가할 때는 `one_string = String.valueOf(c).repeat(k)`
- return할 때 `return answer_list.stream().toArray()`하려 했으나 steam()으로 변환 후 toArray() 하면 값은 Object[] 타입이 된다. \
  => toArray()를 할 때 어떻게 만들건지 인수로 넣어줄 수 있고 `answer_list.stream().toArray(String[]::new);` \
   stream을 사용하지 않고 바로 toArray를 사용해 배열을 만들 수도 있다. `answer_list.toArray(new String[0]);`

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- toArray()는 Collection 인터페이스에 있는 메서드로 세개의 버전이 있다.
  1. Object[] toArray()                              // ① 인자 없음
  2. <T> T[] toArray(T[] a)                          // ② 배열을 받음
  3. <T> T[] toArray(IntFunction<T[]> generator)     // ③ 배열 생성 함수를 받음 (Java 11+)
  ---
  Collection은 타입 소거 때문에 실행 중에 원소 타입을 모른다. 대신 배열은 실행 중에도 자기 타입을 알고 있으므로, 2번처럼 배열을 넘겨주면 그 배열의 타입을 보고 같은 타입의 결과 배열을 만든다. \
  배열을 만들 때 넘겨받는 a의 크기에 따라 결과가 달라진다. \
  만약, 리스트 크기보다 넘겨받은 a의 크기가 작다면 같은 타입으로 알맞은 크기의 새 배열을 만들어 반환한다. \
  반대로 리스트 크기보다 넘겨받은 a의 크기가 더 크거나 같으면 넘겨받은 그 배열에 직접 채워서 반환한다. \
  문제에서 풀었던 new String[0]을 넘겨주는 방식이 첫 번째 방식에 해당하는데 크기가 0인 String 배열을 넘겨주니 결과 리스트는 만들고자 하는 리스트의 크기에 맞게 새로운 배열을 만들어 return하는 것 \
  \
  추가로, `answer.toArray(String[]::new)`도 가능하다. (단, Java 11+인 경우만 가능)
  
## 다시 풀 때 기억할 것
-
