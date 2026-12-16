# 회고

## 접근 방식
- 처음 떠올린 방법: HashMap<Integer, Integer>에 등수, 번호를 넣고, 내림차순으로 정렬한 다음 3개를 꺼내 값을 계산
- 최종 선택한 방법과 이유: 동일

## 막혔던 점
- 정렬에서 어떻게 해야하는지 막힘

## 복잡도
- 시간: O( )
- 공간: O( )

## 다른 풀이에서 배운 점
- Map 중에 HashMap이 아니라 TreeMap을 사용하면 Map에 넣으면 정렬이 되어 저장된다.
- Map<순위, 번호>의 쌍을 갖고, rank_num.values()로 1등부터 번호를 뽑아내고 for-each를 돌며 1등부터 번호를 탐색 -> num 변수를 두고 번호 뽑을 때마다 num++

## 다시 풀 때 기억할 것
- 키-값 쌍이 필요 + 저장에 순서가 중요! => TreeMap 떠올리기
- 그런데 순서가 필요없다면 HashMap이 더 빠르다
- 이 문제는 등수(키)를 기준으로 오름차순하기에 그냥 선언해도 되지만, 내림차순으로 정렬할 때는 생성할 때 Compartor를 사용하면 된다.
  ```
  Map<Integer, Integer> rank_num = new TreeMap<>(Compartor.reserveOrder());
  ```
