// 코드 12-24 셋업 메서드에서 사용한 값을 덮어씀

private NameService nameService;
private UserStore userStore;

@Before
public void setUp() {
  nameService = new NameService();
  nameService.set("user1", "도널드 커누스");
  userStore = new UserStore(nameService);
}

@Test
public void shouldReturnNameService() {
  nameService.set("user1", "마거릿 해밀턴");
  UserDetails user = userStore.get("user1");
  assertThat(user.getName()).isEqualTo("마거릿 해밀턴");
}