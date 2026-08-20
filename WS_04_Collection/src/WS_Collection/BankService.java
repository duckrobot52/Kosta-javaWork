package WS_Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankService {
    
    private List<UserDto> userList;
    private List<AccountDto> accountList;
    
    public BankService() {

        userList = new ArrayList<>();
        accountList = new ArrayList<>();
        

        userList.add(new UserDto(100, "장희정", "8253jang@daum.net", "010-8875-8253", false));
        userList.add(new UserDto(200, "이효리", "lee@daum.net", "010-2222-3333", false));
        userList.add(new UserDto(300, "송중기", "song@naver.com", "010-5554-2222", false));
        userList.add(new UserDto(400, "삼순이", "sam@daum.com", "010-2222-2222", false));
        
        accountList.add(new AccountDto(1, "1111-11111", 1000000, 100));
        accountList.add(new AccountDto(2, "2222-22222", 250000, 100));
        accountList.add(new AccountDto(3, "3333-33333", 350000, 100));
        accountList.add(new AccountDto(4, "4444-44444", 150000, 200));
        accountList.add(new AccountDto(5, "5555-55555", 250000, 200));
        accountList.add(new AccountDto(6, "6666-66666", 350000, 300));
        
        System.out.println("---세팅완료!!----");
    }
    

    public List<AccountDto> getAccountList(int userSeq) {
        List<AccountDto> findList = new ArrayList<>();
        
        for (AccountDto account : accountList) {
            if (account.getUserSeq() == userSeq) {
                findList.add(account);
            }
        }
        
        return findList;
    }
    

    public UserDto getUserDetail(int userSeq) {
        for (UserDto user : userList) {
            if (user.getUserSeq() == userSeq) {
                return user; 
            }
        }
        return null;
    }

    public List<AccountDto> getAccountList() {
        return accountList;
    }


    public List<AccountDto> getAccountListByAcc() {
       
        List<AccountDto> shallowCopy = new ArrayList<>(accountList);
        
     
        Collections.sort(shallowCopy);
        return shallowCopy;
    }


    public List<AccountDto> getAccountListByUserSeq() {
        List<AccountDto> shallowCopy = new ArrayList<>(accountList);
        
       
        Collections.sort(shallowCopy, (o1, o2) -> o1.getUserSeq() - o2.getUserSeq());
        return shallowCopy;
    }
}