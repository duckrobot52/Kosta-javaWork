package com.ws03.service;

import java.util.List;
import com.ws03.dto.AccountDto;
import com.ws03.dto.UserDto;
import com.ws03.dto.AccountException;
import com.ws03.dto.UserException;

public interface BankService {
    
    /**
     * 특정 사용자의 계좌 목록 조회
     * @throws 
     */
    List<AccountDto> getAccountList(int userSeq) throws AccountException;
  
    /**
     * 특정 사용자의 고객 정보 조회
     * @throws 
     */
    UserDto getUserDetail(int userSeq) throws UserException;

    List<AccountDto> getAccountList();

    List<AccountDto> getAccountListSortByBalance();

    List<AccountDto> getAccountListSortByUserSeq();
}