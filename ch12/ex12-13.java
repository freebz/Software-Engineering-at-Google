// 코드 12-13 이름 중첩 패턴의 예

describe("곱셈", function() {
  describe("양수 사용", function() {
    var positiveNumber = 10;
    it("양수와 곱한 결과는 양수", function() {
      expect(positiveNumber * 10).toBeGreaterThan(0);
    });
    it("음수와 곱한 결과는 음수", function() {
      expect(positiveNumber * -10).toBeLessThan(0);
    });
  });
  describe("음수 사용", function() {
    var negativeNumber = -10;
    it("양수와 곱한 결과는 음수", function() {
      expect(negativeNumber * 10).toBeLessThan(0);
    });
    it("음수와 곱한 결과는 양수", function() {
      expect(negativeNumber * -10).toBeGreaterThan(0);
    });
  });
});