// 코드 13-16 상호작용 테스트

@Test public void sortNumbers_quicksortIsUsed() {
  // 모의 객체 프레임워크로 생성한 테스트 대역을 건넵니다.
  NumberSorter numberSorter =
      new NumberSorter(mockQuicksort, mockBubbleSort);

  // 대상 시스템을 호출합니다.
  numberSorter.sortNumbers(newList(3, 1, 2));

  // numberSorter.sortNumbers()가 퀵소트를 이용했는지 검증합니다.
  // mockQuicksort.sort()가 호출되지 않거나(예: mockBubbleSort를 대신 호출)
  // 잘못된 인수를 건네 호출한다면 테스트가 실패할 것입니다.
  verify(mockQuicksort).sort(newList(3, 1, 2));
}