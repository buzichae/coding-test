# 회고

## 접근 방식
- 처음 떠올린 방법: replaceAll을 사용해서 A -> C, B -> A, C -> B로 바꾼다.
- 최종 선택한 방법과 이유: 동일

## 막혔던 점
- 우선 String은 불변 객체이기 때문에 값을 변경할 수 없다. 즉, replaceAll을 하고 이 값을 사용하려면 대입 연산자로 대입까지 해줘야 함.
- String switch_string이라는 객체를 하나 만들어서 replaceAll의 결과를 담아 풀이함.

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- switch_string이라는 변수를 만들지 않아도 기존의 myString에 다시 넣어주면 더 깔끔하다.
- replaceAll를 연달아 사용할 수도 있다.

## 다시 풀 때 기억할 것
-
