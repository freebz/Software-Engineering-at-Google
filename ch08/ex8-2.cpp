// Function that takes a std::unique_ptr<Foo>를 받는 함수
void TakeFoo(std::unique_ptr<Foo> arg);

// 함수를 호출하면 소유권이 이전되고
// 함수 반환 후에는 unique_ptr을 더 이상 사용할 수 없음을 명확하게 알려준다.
std::unique_ptr<Foo> my_foo(FooFactory());
TakeFoo(std::move(my_foo));