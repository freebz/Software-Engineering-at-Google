// 코드 12-11 잘 구조화된 테스트

@Test
public void transferFundsShouldMoveMoneyBetweenAccounts() {
  // Given: 두 개의 계좌. 각각의 잔고는 $150와 $20
  Account account1 = newAccountWithBalance(usd(150));
  Account account2 = newAccountWithBalance(usd(20));

  // When: 첫 번째 계좌에서 두 번째 계좌로 $100 이체
  bank.transferFunds(account1, account2, usd(100));

  // Then: 각 계좌 잔고에 이체 결과가 반영됨
  assertThat(account1.getBalance()).isEqualTo(usd(50));
  assertThat(account2.getBalance()).isEqualTo(usd(120));
}