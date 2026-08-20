package WS_Collection;

import java.util.List;


public class TestView {


    public TestView() {
        System.out.println("***1. 고객 seq 100 에 해당하는 계좌정보 검색하기 *****");
        BankService service = new BankService();
        

        List<AccountDto> accountList = service.getAccountList(100);
        
        if (accountList == null || accountList.isEmpty()) {
            System.out.println("회원의 계좌정보가 없습니다. ");
        } else {
            System.out.println("회원계좌개수 : " + accountList.size());
          
            for (AccountDto dto : accountList) {
                System.out.println(dto.getAccountSeq() + " , " 
                        + dto.getAccountNumber() + " , " + dto.getUserSeq());
            }
        }
        
        System.out.println("\n\n***2. userSeq에 해당하는 고객의 정보 *************");

        UserDto userDto = service.getUserDetail(300); 
        if (userDto != null) {
            System.out.print(userDto.getUserSeq() + " , " + userDto.getName() + " , " + userDto.getEmail() + " , ");
            System.out.println(userDto.getPhone() + " , " + userDto.isSleep());
        } else {
            System.out.println("회원의 정보가 없습니다.");
        }

        System.out.println("\n\n***3. 모든 계좌 목록 출력 *************");
        List<AccountDto> allAccounts = service.getAccountList();
        for (AccountDto dto : allAccounts) {
            System.out.println(dto);
        }

        System.out.println("\n\n***4. 잔고(Balance) 기준 정렬 목록 출력 *************");
        List<AccountDto> sortByBalance = service.getAccountListSortByBalance();
        for (AccountDto dto : sortByBalance) {
            System.out.println(dto);
        }

        System.out.println("\n\n***5. 사용자 일련번호(UserSeq) 기준 정렬 목록 출력 *************");
        List<AccountDto> sortByUserSeq = service.getAccountListSortByUserSeq();
        for (AccountDto dto : sortByUserSeq) {
            System.out.println(dto);
        }
    }

    public static void main(String[] args) {
        
        new TestView();
    } 
}