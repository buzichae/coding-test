# 회고

## 접근 방식
- 처음 떠올린 방법: stream().filter() 사용해서 해당 문자열에 ad 없을 때만 모아서 toArray()로 반환
- 최종 선택한 방법과 이유: 동일

## 막혔던 점
- IntStream, LongStream, DoubleStream에서는 자료형이 정해져있기에 바로 toArray()로 배열을 만들 수 있지만 String은 불가능
- Arrays.stream(strArr)으로 만들고 .toArray()를 하면 자료형은 Object[] => 이걸 바로 String[]에 연결할 수 없음(타입 소거 때문)
- Arrays.stream(strArr).toArray(String[]::new)로 String[] 배열을 정해서 만들고 반환

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- 

## 다시 풀 때 기억할 것
- stream은 종류에 따라 자료형이 바로 결정되는 것이 있고 Object[]로 정해지는 것이 있음
