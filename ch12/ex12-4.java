// 코드 12-4 상호작용 테스트(깨지기 쉽다)

@Test
public void shouldWriteToDatabase() {
  accounts.createUser("foobar");
  verify(database).put("foobar");  // 데이터베이스의 put() 메서드가 호출됐는지 확인
}