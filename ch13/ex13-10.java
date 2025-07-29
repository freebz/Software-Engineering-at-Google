// 코드 13-10 @DoNotMock 애너테이션

@DoNotMock("모의 객체 대신 SimpleQuery.create()를 이용하세요.")
public abstract class Query {
  public abstract String getQueryValue();
}