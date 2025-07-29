// 코드 13-7 간단한 가짜 객체

// 가짜 객체는 빠르고 쉽게 만들 수 있습니다.
AuthorizationService fakeAuthorizationService =
    new fakeAuthorizationService();
AccessManager accessManager = new AccessManager(fakeAuthorizationService);

// 모르는 사용자의 ID로는 접근을 불허합니다.
assertFalse(accessManager.userHasAccess(USER_ID));

// 사용자 ID를 인증 서비스에 등록한 다음에는 접근을 허용합니다.
fakeAuthorizationService.addAuthorizedUser(new User(USER_ID));
assertThat(accessManager.userHasAccess(USER_ID)).isTrue();