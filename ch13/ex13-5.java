// 코드 13-5 테스트 대역 건네기

PaymentProcessor paymentProcessor =
    new PaymentProcessor(new TestDoubleCreditCardService());