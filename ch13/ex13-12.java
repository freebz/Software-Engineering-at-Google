// 코드 13-12 응답을 시뮬레이션하기 위해 스텁 사용

@Test public void getTransactionCount() {
  transactionCounter = new transactionCounter(mockCreditCardServer);
  // 스텁을 이용해 트랙잭션 3개를 반환합니다.
  when(mockCreditCardServer.getTransactionCount()).thenReturn(
      newList(TRANSACTION_1, TRANSACTION_2, TRANSACTION_3));
  assertThat(transactionCounter.getTransactionCount()).isEqualTo(3);
}i