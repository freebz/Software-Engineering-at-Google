// 코드 12-10 행위 주도 테스트

@Test
public void displayTransactionResults_showsItemName() {
  transactionProcessor.displayTransactionResults(
      new User(), new Transaction("물품"));
  assertThat(ui.getText()).contains("물품을(를) 구입하셨습니다.");
}

@Test
public void displayTransactionResults_showsLowBalanceWarning() {
  transactionProcessor.displayTransactionResults(
      newUserWithBalance(
          LOW_BALANCE_THRESHOLD.plus(dollars(2))),
      new Transaction("물품", dollars(3)));
  assertThat(ui.getText()).contains("잔고가 부족합니다!");
}