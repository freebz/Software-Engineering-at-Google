// 코드 12-2 거래 API의 구현을 바로 검증하는 경솔한 테스트

@Test
public void emptyAccountShouldNotBeValid() {
  assertThat(processor.isValid(newTransaction().setSender(EMPTY_ACCOUNT)))
      .isFalse();
}

@Test
public void shouldSaveSerializedData() {
  processor.saveToDatabase(newTransaction()
      .setId(123)
      .setSender("me")
      .setRecipient("you")
      .setAmout(100));
  assertThat(database.get(123)).isEqualTo("me,you,100");
}