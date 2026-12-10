# 회고

## 접근 방식
- 처음 떠올린 방법: for문으로 하나씩 접근하고 if(flag[i])의 결과에 따라 추가, 삭제를 진행. 추가는 String으로 변환하여 repeat(arr[i]*2) -> 다시 int형으로 변환하여 add
- 최종 선택한 방법과 이유: string으로 반복하고 int로 돌리면 각각 하나의 숫자가 되는 것이 아니라 합쳐서 한 숫자로 변환이 됨 -> Collections.nCopies 메소드 사용

## 막혔던 점
- string으로 해결하려 했지만 위와 같은 문제 발생
- flag[i]가 true인 경우 `arrlist.addAll(Collections.nCopies(arr[i] * 2, arr[i])`로 값을 추가한다.
- flag[i]가 false인 경우 `arrlist.sublist(arrlist.size() - arr[i], arrlist.size())`로 값을 삭제한다.

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- 

## 다시 풀 때 기억할 것
- string을 int로 변환한다면 일의 자리 수로 각각 반환하는 것이 아니라 각 자리 수의 의미를 갖고 반환된다.
- ArrayList에서 값을 n개 삭제하려면 sublist + clear 조합을 사용하면 된다.
- sublist(from, to) => from은 포함, to는 미포함하여 범위를 조정한다.
- clear() => 해당 위치의 리스트로 모두 삭제한다.
