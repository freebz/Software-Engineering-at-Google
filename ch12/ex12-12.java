// 코드 12-12 when/then 발록을 교대로 배치한 테스트

@Test
public void shouldTimeOutConnections() {
  // Given: 사용자는 두 명
  User user1 = newUser();
  User user2 = newUser();

  // And: 빈 연결 풀(타임아웃은 10분)
  Pool pool = newPool(Duration.minutes(10));

  // When: 두 사용자 모두 풀에 연결
  pool.connect(user1);
  pool.connect(user2);

  // Then: 풀의 연결 수는 2임
  assertThat(pool.getConnections()).hasSize(2);

  // When: 20분 경과
  clock.advance(Duration.minutes(20));

  // Then: 풀의 연결 수는 0임
  assertThat(pool.getConnections()).isEmpty();

  // And: 두 사용자 모두 연결이 끊어졌음
  assertThat(user1.isConnected()).isFalse();
  assertThat(user2.isConnected()).isFalse();
}