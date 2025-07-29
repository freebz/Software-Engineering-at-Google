// 코드 12-1 은행 거래 API

public void processTransaction(Transaction transaction) {
  if (isValid(transaction)) {
    saveToDatabase(transaction);
  }
}

private boolean isValid(Transaction t) {
  return t.getAmount() < t.getSender().getBalance();
}

private void saveToDatabase(Transaction t) {
  String s = t.getSender() + "," + t.getRecipient() + "," + t.getAmount();
  database.put(t.getId(), s);
}

public void setAccountBalance(String accountName, int balance) {
  // 잔고를 데이터베이스에 직접 기록한다.
}

public void getAccountBalance(String accountName) {
  // 계좌 잔고를 확인하기 위해 데이터베이스로부터 거래 정보를 읽어온다.
}