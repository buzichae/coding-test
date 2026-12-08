# 회고

## 접근 방식
- 처음 떠올린 방법: replaceAll("x", " ")으로 x의 값을 공백으로 대체하고, split(" ")으로 문자열들을 반환 -> for문 돌면서 해당 문자열의 length를 새로운 배열에 넣음
- 최종 선택한 방법과 이유: replaceAll으로 x를 공백으로 대체하지 않아도 split("x")으로 하면 한번에 split 할 수 있음

## 막혔던 점
- split("x")을 하면 자동으로 끝에 있는 공백은 제거한다. 하지만 문제에서는 마지막 공백도 길이를 반환해서 값을 도출해야 했음
- split 메소드는 매개변수가 2개인 것도 있는데 `public String[] split(String regex, int limit)` 으로 limit는 결과 배열의 최대 길이를 의미한다. 
- limit > 0 인 경우 => split("x", 3) x를 기준으로 나눌건데 최대 3개까지 나눠라
    \nex) myString = "oxooxoooxoooox"; myString.split("x", 3);  // => 이렇다면 ("o", "oo", "oooxoooox")로 x가 더 있어도 나누지 않고 최대 limit의 수만큼이 될 때까지만 나눈다.
- limit = 0 인 경우 => 끝까지 나눈 다음, 맨 뒤의 빈 문자열을 버려라
    ex) myString = "oxooxoooxoooox"; myString.split("x", 0);  // => ("o", "oo", "ooo", "oooo")으로 맨 뒤의 빈 문자열을 버리고 x를 기준으로 모두 나눈다. 즉, 매개변수가 1개인 split이랑 동일한 동작
- limit < 0 인 경우 => 끝까지 나누고, 빈 문자열도 전부 남겨라
    ex) myString = "oxooxoooxoooox"; myString.split("x", -1); // => ("o", "oo", "ooo", "oooo", "")으로 맨 뒤의 문자열도 버리지 않고 모두 나눈다. 

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- 

## 다시 풀 때 기억할 것
- split은 매개변수가 2개인 것도 존재한다.
