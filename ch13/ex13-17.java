// 코드 13-17 상태 변경과 상태 유지 상호 작용

@Test public void grantUserPermission() {
  UserAuthorizer userAuthorizer =
      new UserAuthorizer(mockUserService, mockPermissionDatabase);
  when(mockPermissionService.getPermission(FAKE_USER)).thenReturn(EMPTY);

  // 대상 시스템을 호출합니다.
  userAuthorizer.grantPermission(USER_ACCESS);

  // addPermissio()은 상태 변경 함수입니다.
  // 따라서 호출 여부를 검증하는 상호작용 테스트를 하기에 적합합니다.
  verify(mockPermissionDatabase).addPermission(FAKE_USER, USER_ACCESS);

  // getPermission()은 상태 유지 함수이므로 다음 코드는 불필요합니다.
  // 참고로, 네 번째 줄에서 getPermission()을 스텁으로 대체했는데
  // 이는 상호작용 테스트가 필요 없을 거라는 단서입니다.
  verify(mockPermissionDatabase).getPermission(FAKE_USER);
}