# 회고

## 접근 방식
- 처음 떠올린 방법: for(int a : arr)로 하나씩 꺼내고 for(int i = 0; i < a; i++)로 해당 횟수만큼 반복하여 ArrayList에 add. 이후 ArrayList를 int[]로 변환
- 최종 선택한 방법과 이유: 동일

## 막혔던 점
- ArrayList를 int[]로 바꿀 때 주로 ArrayList의 size를 파악 -> 그에 맞는 int배열을 선언 -> for문 돌려서 하나씩 옮기는 방식을 사용했는데, ArrayList에서 한 줄로 옮기는 방식도 알고 싶어짐
- arrlist.toArray() -> ArrayList에는 toArray() 메소드가 있긴 하지만 반환 타입이 Object[]이기에 맞지 않음!

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- stream을 사용하면 한 번에 된다.
```
arrlist.stream().mapToInt(Integer[]::intValue).toArray();
```

## 다시 풀 때 기억할 것
-
