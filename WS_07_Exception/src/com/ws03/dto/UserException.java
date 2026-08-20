package com.ws03.dto;

/**
 * 고객 정보를 찾지 못했을 때 발생하는 사용자 정의 예외
 */
public class UserException extends Exception {
    
    public UserException() {
        super("고객 정보를 찾을 수 없습니다.");
    }
    
    public UserException(String message) {
        super(message);
    }
}