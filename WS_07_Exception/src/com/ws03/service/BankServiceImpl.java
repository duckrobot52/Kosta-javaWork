package com.ws03.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.ws03.dto.AccountDto;
import com.ws03.dto.AccountDtoExtends;
import com.ws03.dto.UserDto;


public class BankServiceImpl implements BankService {
    
    private List<UserDto> userList;
    private List<AccountDto> accountList;
    
    public BankServiceImpl() {
        userList = new ArrayList<UserDto>(); 
        accountList = new ArrayList<AccountDto>(); 
        
        
        userList.add(new UserDto(100, "장희정", "8253jang@daum.net", "010-8875-8253", false));
        userList.add(new UserDto(200, "이효리", "lee@daum.net", "010-2222-3333", false));
        userList.add(new UserDto(300, "송중기", "song@naver.com", "010-5554-2222", false));
        userList.add(new UserDto(400, "삼순이", "sam@daum.com", "010-2222-2222", false));
        
     
        accountList.add(new AccountDto(1, "1111-11111", 1000000, 100));
        accountList.add(new AccountDtoExtends(2, "2222-22222", 250000, 100, 50000, 12));
        accountList.add(new AccountDto(3, "3333-33333", 350000, 100));
        
        accountList.add(new AccountDto(4, "4444-44444", 150000, 200));
        accountList.add(new AccountDtoExtends(5, "5555-55555", 250000, 200, 100000, 24));
        
        accountList.add(new AccountDto(6, "6666-66666", 350000, 300));
        
        System.out.println("---WS_06 (LoanAccountDto 제외) 세팅완료!!----");
    }
    

    @Override
    public List<AccountDto> getAccountList(int userSeq) {
        List<AccountDto> searchAccountDtoList = new ArrayList<>();
        
        
        for (AccountDto dto : accountList) {
            if (dto.getUserSeq() == userSeq) {
                searchAccountDtoList.add(dto);
            }
        }
        return searchAccountDtoList;
    }
    

    @Override
    public UserDto getUserDetail(int userSeq) {
        for (UserDto user : userList) {
            if (user.getUserSeq() == userSeq) {
                return user; 
            }
        }
        return null;
    }


    @Override
    public List<AccountDto> getAccountList() {
        return accountList;
    }


    @Override
    public List<AccountDto> getAccountListSortByBalance() {
       
        List<AccountDto> shallowCopy = new ArrayList<AccountDto>(accountList);
        Collections.sort(shallowCopy); // AccountDto의 compareTo()에 의해 잔고 순 정렬[cite: 20]
        return shallowCopy;
    }


    @Override
    public List<AccountDto> getAccountListSortByUserSeq() {
        List<AccountDto> shallowCopy = new ArrayList<AccountDto>(accountList);
       
        Collections.sort(shallowCopy, (a, b) -> a.getUserSeq() - b.getUserSeq());
        return shallowCopy;
    }
}