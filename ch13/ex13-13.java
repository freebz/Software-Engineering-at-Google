// 코드 13-13 스텁을 과용하는 예

@Test public void creditCardIsChanged() {
  // 모의 객체 프레임워크로 생성한 테스트 대역을 건넵니다.
  paymentProcessor =
      new PaymentProcessor(mockCreditCardServer, mockTransactionProcessor);
  // 테스트 대역들이 함수를 스텁하여 뭉갭니다.
  when(mockCreditCardServer.isServerAvailable()).thenReturn(true);
  when(mockTransactionProcessor.beginTransaction()).thenReturn(transaction);
  when(mockCreditCardServer.initTransaction(transaction)).thenReturn(true);
  when(mockCreditCardServer.pay(transaction, creditCard, 500))
      .thenReturn(false);
  when(mockTransactionProcessor.endTransaction()).thenReturn(true);
  // 대상 시스템을 호출합니다.
  paymentProcessor.processPayment(creditCard, Money.dollars(500));
  // pay() 메서드가 거래 내역을 실제로 전달했는제는 확인할 방법이 없습니다.
  // 검증할 수 있는 것은 그저 pay() 메서드가 호출되었다는 사실뿐입니다.
  verify(mockCreditCardServer).pay(transaction, creditCard, 500);
}