# 회고

## 접근 방식
- 처음 떠올린 방법: if - else if - else if - else로 각 조건에 맞는 값 찾기 + 배열의 원소 합은 stream 이용하기
- 최종 선택한 방법과 이유:

## 막혔던 점
- 

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- `Integer.compare` 사용하면 쉽게 구할 수 있다.
```
    int answer = Integer.compare(arr1.length, arr2.length);
    if(answer == 0) {
      anwer = Integer.compare(IntStream.of(arr1).sum(), IntStream.of(arr2).sum());
    }
```

## 다시 풀 때 기억할 것
-
