// 코드 13-6 모의 객체 프레임워크

class PaymentProcessorTest {
  ...
  PaymentProcessor paymentProcessor;

  // 단 한 줄로 CreditCardService의 테스트 대역을 생성
  @Mock CreditCardService mockCreditCardService;
  @Before public void setUp() {
    // 대상 시스템에 테스트 대역을 건넴
    paymentProcessor = new PaymentProcessor(mockCreditCardService);
  }
  @Test public void chargeCreditCardFails_returnFalse() {
    // 테스트 대역에 특정한 행위를 지시함: 정확하게는 chargeCreditCard() 메서드를
    // 호출하면 무조건 false를 반환하도록 했습니다. 메서드 인수로 any()를 지정했는데,
    // 이는 입력으로 무엇이 들어오든 상관하지 말라는 의미입니다.
    when(mockCreditCardService.chargeCreditCard(any(), any()))
        .thenReturn(false);
    boolean success = paymentProcessor.makePayment(CREDIT_CARD, AMOUNT);
    assertThat(success).isFalse();
  }
}