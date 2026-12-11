# 회고

## 접근 방식
- 처음 떠올린 방법: 중복되는 값은 없어야 한다는 것이기에 set을 사용해보자. for문 돌아서 모두 set에 넣는데, 크기가 k랑 같아지면 break한다. 모두 돌고 k보다 크기가 작으면 -1을 add한다.
- 최종 선택한 방법과 이유: 크기가 k인 배열을 선언하고 for-each문으로 값을 하나씩 대입

## 막혔던 점
- 마지막에 set의 크기와 k를 비교해서 k보다 작으면 같아질 때까지 -1을 add하려 했지만 set의 특성으로 중복되는 값이 저장되지 않았음.
- 크기가 k인 배열을 먼저 생성한 후에 `Arrays.fill(answer, -1)`로 int배열에 -1을 초기값으로 갖도록 함 -> for-each문으로 set에 있는 값을 하나씩 int배열로 이동

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- 

## 다시 풀 때 기억할 것
- 지금 문제에서는 for-each를 돌 때 set를 `setint.stream().mapToInt(Integer::intValue).toArray()`로 배열을 만든 후에 for문을 돌지만 사실 그냥 for(int a : setint)처럼 set을 바로 사용할 수 있다.
