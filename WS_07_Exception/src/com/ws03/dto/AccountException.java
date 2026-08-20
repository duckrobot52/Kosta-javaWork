package com.ws03.dto;

/**
 * 계좌 정보를 찾지 못했을 때 발생하는 사용자 정의 예외
 */
public class AccountException extends Exception {
    
    public AccountException() {
        super("계좌 정보를 찾을 수 없습니다.");
    }
    
    public AccountException(String message) {
        super(message);
    }
}