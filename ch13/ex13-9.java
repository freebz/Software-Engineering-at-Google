// 코드 13-9 상호작용 테스트

// 모의 객체 프레임워크로 생성한 테스트 대역을 건넵니다.
AccessManager accessManager = new AccessManager(mockAuthorizationService);
accessManager.userHasAccess(USER_ID);

// accessManager.userHasAccess(UsER_ID)가
// mockAuthorizationService.lookupUser(USER_ID)를 호출하지 않았다면
// 테스트 실패합니다.
verify(mockAuthorizationService).lookupUser(USER_ID);