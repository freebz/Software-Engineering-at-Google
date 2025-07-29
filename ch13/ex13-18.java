// 코드 13-18 과하게 상세한 상호작용 테스트

@Test public void displayGreeting_renderUserName() {
  when(mockUserService.getUserName()).thenReturn("Fake User");
  userGreeter.displayGreeting();  // 대상 시스템을 호출합니다.

  // setText()에 건네는 인수 중 하나라도 바뀌면 테스트가 실패할 것입니다.
  verify(userPrompt).setText("Fake User", "Good morning!", "Version 2.1");

  // setIcon() 호출은 이 테스트와 관련 없는 부수적인 동작일 뿐이지만
  // 호출되지 안으면 테스트는 실패합니다.
  verify(userPrompt).setIcon(IMAGE_SUNSHINE);
}