// 코드 12-18 Go 언어의 테스트 단정문

result := Add(2, 3)
if result != 5 {
	t.Errorf("Add(2, 3) = %v, want %v", result, 5)
}