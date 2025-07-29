// 코드 13-14 스텁을 사용하지 않도록 리팩터링

@Test public void creditCardIsChanged() {
  paymentProcessor =
      new PaymentProcessor(creditCardServer, transactionProcessor);
  // 대상 시스템을 호출합니다.
  paymentProcessor.processPayment(creditCard, Money.dollars(500));
  // 신용카드 서버의 상태를 조회하여 지불 결과가 잘 반영됐는지 확인합니다.
  assertThat(creditCardServer.getMostRecentChange(creditCard))
      .isEqualTo(500);
}