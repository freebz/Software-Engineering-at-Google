# 코드 12-22 도우미 메서드를 사용해 값을 공유하는 예

# 도우미 메서드는 각 매개변수에 임의의 기본값을 정의하여 생성자를 래핑합니다.
def newContact(
    firstName="Grace", lastName="Hopper", phoneNumber="555-123-4567"):
  return Contact(firstName, lastName, phoneNumber)

# 테스트는 필요한 매개변수의 값만 설정하여 도우미를 호출합니다.
def test_fullNameShouldCombineFirstAndLastNames(self):
  def contact = newContact(firstName="에이다", lastName="러브레이스")
  self.assertEqual(contact.fullName(), "에이다 러브레이스")

// 자바처럼 이름 있는 매개변수를 지원하지 않는 언어에서는 생성 중인 값을 표현하는
// 가변 '빌더' 객체를 반환하는 식으로 이름 있는 매개변수를 흉내낼 수 있습니다.
private static Contact.Builder newContact() {
  return Contact.newBuilder()
    .setFirstName("그레이스")
    .setLastName("호퍼")
    .setPhoneNumber("555-123-4567");
}

// 테스트는 빌더의 메서드들을 호출하여 필요한 매개변수만 덮어쓴 다음
// build()를 호출하여 최종 값을 얻습니다.
@Test
public void fullNameShouldCombineFirstAndNames() {
  Contact contact = newContact()
      .setFirstName("에이다")
      .setLastName("러브레이스")
      .build();

  assertThat(contact.getFullName()).isEqualTo("에이다 러브레이스");
}