// 코드 13-1 신용카드 서비스

class PaymentProcessor {
  private CreditCardService creditCardService;
  ...
  boolean makePayment(CreditCard creditCard, Money amount) {
    if (creditCard.isExpired()) { return false; }
    boolean success =
        creditCardService.changeCreditCard(creditCard, amount);
    return success;
  }
}