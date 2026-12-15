# 회고

## 접근 방식
- 처음 떠올린 방법: Map을 사용해서 <길이, 문자열을 담은 배열> 형으로 정리한 후 가장 긴 배열의 값을 구하려고 함.
- 최종 선택한 방법과 이유: Map에 <길이, 문자열 개수> 형으로 정하고 map.values()로 값을 뽑아낸 다음 Max()로 최대값 구함

## 막혔던 점
- 마지막에 .values()로 뽑아낸 값을 처리하는 과정

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- map.values()를 하면 Collection<Integer> 형이 나온다.
- 거기에 .stream()을 해서 Stream<Integer> 형으로 만든다.
- 이후 .max()를 사용할건데 여기에는 비교 기준을 인자로 넣어주어야 하고 Integer에 있는 static 메서드 compare(int x, int y)를 사용한다.
- max(Integer::compare)를 하면 Optional<Integer> 값이 나오는데 이 값은 자동으로 Integer 값으로 변환되지 않는다. 그래서 .get() 메서드를 사용해 Optional 형의 값을 Integer 형태로 빼내야 한다.

## 다시 풀 때 기억할 것
-
