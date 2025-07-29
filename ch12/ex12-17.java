// 코드 12-17 Truth 라이브러리를 이용한 단정문 작성

Set<String> colors = ImmutableSet.of("red", "green", "blue");
assertTrue(colors.contains("orange"));  // JUnit
assertThat(colors).contains("orange");  // Truth