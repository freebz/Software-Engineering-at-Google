// 코드 12-8 거래 처리 코드

public void displayTransactionResults(User user, Transaction transaction) {
  ui.showMessage(transaction.getItemName() + "을(를) 구입하셨습니다.");
  if (user.getBalance() < LOW_BALANCE_THRESHOLD) {
    ui.showMessage("경고: 잔고가 부족합니다!");
  }
}