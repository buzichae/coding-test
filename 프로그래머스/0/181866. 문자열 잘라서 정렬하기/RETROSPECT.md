# 회고

## 접근 방식
- 처음 떠올린 방법: stream 사용해서 한번에 return 할 수 있으면 좋겠다. 
- 최종 선택한 방법과 이유: `Arrays.stream(myString.split("x")).sorted().toArray();`로 해봤지만 실패 -> ArrayList 사용해서 빈문자열이 아닌 경우만 대입하도록 해결

## 막혔던 점
- 테스트는 통과했지만 제출하면 모두 실패가 나왔고
- 빈 문자열은 빼고 생각해야 했기에 x가 가장 앞에 오거나 x가 연달아 나오는 경우를 제외했어야 했음
- stream의 방식이 아닌 다른 방식을 사용

## 복잡도
- 시간: O(n log n)
- 공간: O(n)

## 다른 풀이에서 배운 점
- stream의 filter를 사용하면 빈문자열을 거를 수 있다
```
return Arrays.stream(myString.split("x")).filter(s -> !s.isEmpty()).sorted().toArray(String[]::new);
```
- 추가로 ArrayList.sort()를 할 때 sort 뒤에 정렬 기준을 나타내는 매개변수가 필요하다. 그냥 sort()로는 해결할 수 없음.
- ArrayList.sort(null)을 하면 기본인 오름차순으로 정렬되고, ArrayList.sort(Comparator.naturlOrder())처럼 Comparator를 import한 후에 사용할 수 있다.

## 다시 풀 때 기억할 것
-
