// 코드 12-23 셋업 메서드에서 사용한 값에 의존

private UserStore userStore;

@Before
public void setUp() {
  nameService = new NameService();
  nameService.set("user1", "도널드 커누스");
  userStore = new UserStore(nameService);
}

// 수십 개의 다를 테스트들...

@Test
public void shouldReturnNameService() {
  UserDetails user = userStore.get("user1");
  assertThat(user.getName()).isEqualTo("도널드 커누스");
}