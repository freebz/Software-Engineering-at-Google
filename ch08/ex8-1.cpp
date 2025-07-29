// Foo*를 받는 함수. 전달받은 포인터의 소유권
// 누구에게 있는지 알 수 없다.
void TakeFoo(Foo* arg);

// 함수 호출이 끝난 후 소유권을 누가 가지게 될지에 대해
// 코드를 읽는 이에게 아무런 정보도 주지 않는다.
Foo* my_foo(NewFoo());
TakeFoo(my_foo);