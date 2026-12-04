package com.ssh.budget.transaction.exception;

public class TransactionNotFoundException extends RuntimeException {

    /**
     * 조회하거나 변경할 수 있는 거래를 찾지 못했음을 나타낸다.
     */
    public TransactionNotFoundException() {
        super("거래를 찾을 수 없습니다.");
    }
}
