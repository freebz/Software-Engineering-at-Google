// 코드 13-11 가짜 파일시스템

// FileSystem 인터페이스를 구현하는 가짜 객체입니다
// 실제 구현도 같은 인터페이스를 이용합니다.
public class FakeFileSystem implements FileSystem {
  // 파일 이름과 파일 내용의 매핑 정보를 저장합니다.
  // 테스트에서 디스크 I/O를 하지 않도록 파일들을 메모리에 저장합니다.
  private Map<String, String> files = new HashMap<>();
  @Override
  public void writeFile(String fileName, String contents) {
    // 파일 이름과 해당 파일의 내용을 맵에 추가합니다.
    files.add(fileName, contents);
  }
  @Override
  public String readFile(String fileName) {
    String contents = files.get(fileName);
    // 실제 구현은 파일을 찾을 수 없을 때 예외를 던집니다.
    // 따라서 가짜 객체에서도 같은 예외를 던져줍니다.
    if (contents == null) { throw new FileNotFoundException(fileName); }
    return contents;
  }
}