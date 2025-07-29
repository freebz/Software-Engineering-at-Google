// 코드 13-8 스텁

// 모의 객체 프레임워크로 생성한 테스트 대역을 건넵니다.
AccessManager accessManager = new AccessManager(mockAuthorizationService);

// USER_ID에 해당하는 사용자를 찾지 못하면(null을 반환하면) 접근을 불허합니다.
when(mockAuthorizationService.lookupUser(USER_ID)).thenReturn(null);
assertThat(accessManager.userHasAccess(USER_ID)).isFalse();

// null이 아니면 접근을 허용합니다.
when(mockAuthorizationService.lookupUser(USER_ID)).thenReturn(USER);
assertThat(accessManager.userHasAccess(USER_ID)).isTrue();