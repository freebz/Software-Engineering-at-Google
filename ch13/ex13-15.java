// 코드 13-15 상태 테스트

@Test public void sortNumbers() {
  NumberSorter numberSorter = new NumberSorter(quicksort, bubbleSort);
  // 대상 시스템을 호출합니다.
  List sortedList = numberSorter.sortNumbers(newList(3, 1, 2));
  // 반환된 리스트가 정렬되어 있는지 검증합니다.
  // 결과가 올바르다면 어떤 정렬 알고리즘을 이용했는지는 상관 없습니다.
  assertThat(sortedList).isEqualTo(newList(1, 2, 3));
}