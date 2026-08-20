package com.ws03.view;

import java.util.List;

import com.ws03.dto.AccountDto;
import com.ws03.dto.UserDto;
import com.ws03.dto.AccountException;
import com.ws03.dto.UserException;
import com.ws03.service.BankService;
import com.ws03.service.BankServiceImpl;

public class TestView02 {
 
    public TestView02() {
        
        BankService bankService = new BankServiceImpl();
        
        System.out.println("1. 모든 계좌정보 조회 ------");
        print(bankService.getAccountList());
        
        System.out.println("2. 잔액기준으로 정렬하기 -------------");
        print(bankService.getAccountListSortByBalance());
        
        System.out.println("3. UserSeq 기준으로 정렬하기 -------------");
        print(bankService.getAccountListSortByUserSeq());
        
        System.out.println("4. 100번 고객의 계좌 조회  ------");
        try {
            List<AccountDto> list100 = bankService.getAccountList(100);
            print(list100);
        } catch (AccountException e) {
            System.out.println("[예외 발생] " + e.getMessage());
        }

        System.out.println("5. 500번 고객의 계좌 조회  ------");
        try {
            List<AccountDto> list500 = bankService.getAccountList(500);
            print(list500);
        } catch (AccountException e) {
            System.out.println("[예외 발생] " + e.getMessage());
        }

        System.out.println("6. 200번 고객 상세 조회  ------");
        try {
            UserDto user200 = bankService.getUserDetail(200);
            System.out.println(user200);
        } catch (UserException e) {
            System.out.println("[예외 발생] " + e.getMessage());
        }

    }
    
    public static void print(List<AccountDto> accountList) {
        for (AccountDto accountDto : accountList) {
            System.out.println(accountDto);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        new TestView02();
    }
}