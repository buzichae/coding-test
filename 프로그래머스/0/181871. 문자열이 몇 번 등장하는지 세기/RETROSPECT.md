# 회고

## 접근 방식
- 처음 떠올린 방법: for문 돌면서 myString의 값을 하나씩 보고, isSame이라는 재귀함수를 만들어서 판별
- 최종 선택한 방법과 이유: 동일

## 막혔던 점
- 

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- String에는 startWith가 있고, char로 시작하는 것이 아닌 String으로 시작하는 것과 비교 가능
```
for(int i = 0; i < myString.length() - pat.length(); i++) {
  if(myString.startWith(pat, i)) answer++;
}
```

## 다시 풀 때 기억할 것
- 
