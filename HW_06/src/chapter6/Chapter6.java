package chapter6;

//import java.util.Scanner;

public class Chapter6 {
	/**
	 * chapter5 
	 * 1번 답 4 
	 * 2번 답 3 
	 * 3번 답 1
	 *
	 * chapter6 문제 
	 * 1번 3 
	 * 2번 4 
	 * 3번 4 
	 * 4번 3 
	 * 5번 3 
	 * 6번 4 
	 * 7번 2 
	 * 8번 2 
	 * 9번 2 
	 * 10번 4 
	 * 11번 3
	 */
//		 12번 
//		public class Member{
//			private String name; // 답 필드
//			public Member(String name); // 답 생성자
//			public void setName(String name);// 답 메소드
//		}

//		 13번 
//	public class Member {
//		private String name;
//		private String id;
//		private String password;
//		private int age;
//
//		public Member(String name, String id, String password, int age) {
//			this.name = name;
//			this.id = id;
//			this.password = password;
//			this.age = age;
//		}
//
//	}
//		 14번
//	public static class Member {
//		private String name;
//		private String id;
//		private String password;
//		private int age;
//
//		public Member(String name, String id) {
//			this.name = name;
//			this.id = id;
//		}
//
//		public void userInfo() {
//			System.out.println("이름 : " + name + "\t" + "아이디 : " + id);
//		}
//		
//	}
//
//		 15번
//	public static class MemberService {
//		public boolean login(String id, String password) {
//			if ("hong".equals(id) && "12345".equals(password)) {
//				return true;
//			}
//			return false;
//		}
//
//		public void logout(String id) {
//			System.out.println(id + "님이 로그아웃 되었습니다.");
//		}
//	}
//
//	public static void main(String[] args) {
//
//		Member user1 = new Member("홍길동", "hong");
//		user1.userInfo();
//
//		MemberService memberService = new MemberService();
//		boolean result = memberService.login("hong", "12345");
//		
//		if (result) {
//			System.out.println("로그인 되었습니다.");
//			memberService.logout("hong");
//		} else {
//			System.out.println("id 또는 password가 올바르지 않습니다.");
//		}
//	}
//}

// 16번 
//	static class Printer{
//		public void println(int value) {
//			System.out.println(value);
//		}
//		public void println(boolean value) {
//			System.out.println(value);
//		}
//		public void println(double value) {
//			System.out.println(value);
//		}
//		public void println(String value) {
//			System.out.println(value);
//		}
//	}
//	public static void main(String[] args) {
//		Printer printer = new Printer();
//		printer.println(10);
//		printer.println(true);
//		printer.println(5.7);
//		printer.println("홍길동");
//	}
// 17번
//	class Printer{
//	public static void println(int value) {
//		System.out.println(value);
//	}
//	public static void println(boolean value) {
//		System.out.println(value);
//	}
//	public static void println(double value) {
//		System.out.println(value);
//	}
//	public static void println(String value) {
//		System.out.println(value);
//	}
//}
//public class Printer2{
//	public static void main(String[] args) {
//		Printer.println(10);
//		Printer.println(true);
//		Printer.println(5.7);
//		Printer.println("홍길동");
//	}	
//}
//18번
//	public static class ShopService {
//	  
//	    private static final ShopService instance = new ShopService();
//
//	    private ShopService() {
//
//	    }
//
//	    public static ShopService getInstance() {
//	        return instance;
//	    }
//	}
//	public class Main {
//	    public static void main(String[] args) {
//	       
//	        ShopService obj1 = ShopService.getInstance();
//	        ShopService obj2 = ShopService.getInstance();
//
//	       
//	        if (obj1 == obj2) {
//	            System.out.println("같은 ShopService 객체입니다");
//	        } else {
//	            System.out.println("다른 ShopService 객체입니다");
//	        }
//	    }
//	}
//19번
//	public static class Account {
//	
//	    public static final int MIN_BALANCE = 0;
//	    public static final int MAX_BALANCE = 1000000;
//	   
//	    private int balance;
//	   
//	    public Account() {
//	    }
//	 
//	    public int getBalance() {
//	        return this.balance;
//	    }
//  
//	    public void setBalance(int balance) {
//	        if (balance >= MIN_BALANCE && balance <= MAX_BALANCE) {
//	            this.balance = balance;
//	        }
//	        
//	    }
//
//	    public static void main(String[] args) {
//	        Account account = new Account();
//
//	        account.setBalance(10000);
//	        System.out.println("현재 잔고: " + account.getBalance()); 
//
//	        account.setBalance(-100);
//	        System.out.println("현재 잔고: " + account.getBalance()); 
//
//	        account.setBalance(2000000);
//	        System.out.println("현재 잔고: " + account.getBalance()); 
//
//	        account.setBalance(300000);
//	        System.out.println("현재 잔고: " + account.getBalance());
//	    }
//	}
// 20번
//	public static class Account {
//	    private String ano;     
//	    private String owner;   
//	    private int balance;  
//
//	   
//	    public Account(String ano, String owner, int balance) {
//	        this.ano = ano;
//	        this.owner = owner;
//	        this.balance = balance;
//	    }
//
//	   
//	    public String getAno() { return ano; }
//	    public String getOwner() { return owner; }
//	    public int getBalance() { return balance; }
//	    public void setBalance(int balance) { this.balance = balance; }
//	}
//
//	public class BankApplication {
//	    
//	    private static Account[] accountArray = new Account[100];
//	    private static Scanner scanner = new Scanner(System.in);
//
//	    
//	    public static void main(String[] args) {
//	        boolean run = true;
//	        
//	        while (run) {
//	            System.out.println("--------------------------------------------------");
//	            System.out.println("1.계좌생성 | 2.계좌목록 | 3.예금 | 4.출금 | 5.종료");
//	            System.out.println("--------------------------------------------------");
//	            System.out.print("선택> ");
//
//	           
//	            int selectNo = Integer.parseInt(scanner.nextLine());
//
//	            switch (selectNo) {
//	                case 1 -> createAccount();
//	                case 2 -> accountList();
//	                case 3 -> deposit();
//	                case 4 -> withdraw();
//	                case 5 -> {
//	                    run = false;
//	                    System.out.println("프로그램 종료");
//	                }
//	                default -> System.out.println("올바른 번호를 입력하세요.");
//	            }
//	        }
//	    }
//
//	    // 계좌생성
//	    private static void createAccount() {
//	        System.out.println("--------------");
//	        System.out.println("계좌생성");
//	        System.out.println("--------------");
//
//	        System.out.print("계좌번호: ");
//	        String ano = scanner.nextLine();
//
//	        System.out.print("계좌주: ");
//	        String owner = scanner.nextLine();
//
//	        System.out.print("초기입금액: ");
//	        int balance = Integer.parseInt(scanner.nextLine());
//
//	        Account newAccount = new Account(ano, owner, balance);
//
//	        
//	        for (int i = 0; i < accountArray.length; i++) {
//	            if (accountArray[i] == null) {
//	                accountArray[i] = newAccount;
//	                System.out.println("결과: 계좌가 생성되었습니다.");
//	                break;
//	            }
//	        }
//	    }
//
//	    // 계좌목록
//	    private static void accountList() {
//	        System.out.println("--------------");
//	        System.out.println("계좌목록");
//	        System.out.println("--------------");
//
//	        for (Account account : accountArray) {
//	            if (account != null) {
//	                System.out.printf("%s   %s   %d%n", account.getAno(), account.getOwner(), account.getBalance());
//	            }
//	        }
//	    }
//
//	    // 예금
//	    private static void deposit() {
//	        System.out.println("--------------");
//	        System.out.println("예금");
//	        System.out.println("--------------");
//
//	        System.out.print("계좌번호: ");
//	        String ano = scanner.nextLine();
//
//	        System.out.print("예금액: ");
//	        int money = Integer.parseInt(scanner.nextLine());
//
//	        Account account = findAccount(ano);
//	        if (account == null) {
//	            System.out.println("결과: 계좌가 존재하지 않습니다.");
//	            return;
//	        }
//
//	        account.setBalance(account.getBalance() + money);
//	        System.out.println("결과: 예금이 성공되었습니다.");
//	    }
//
//	    // 출금
//	    private static void withdraw() {
//	        System.out.println("--------------");
//	        System.out.println("출금");
//	        System.out.println("--------------");
//
//	        System.out.print("계좌번호: ");
//	        String ano = scanner.nextLine();
//
//	        System.out.print("출금액: ");
//	        int money = Integer.parseInt(scanner.nextLine());
//
//	        Account account = findAccount(ano);
//	        if (account == null) {
//	            System.out.println("결과: 계좌가 존재하지 않습니다.");
//	            return;
//	        }
//
//	        if (account.getBalance() < money) {
//	            System.out.println("결과: 잔액이 부족합니다.");
//	            return;
//	        }
//
//	        account.setBalance(account.getBalance() - money);
//	        System.out.println("결과: 출금이 성공되었습니다.");
//	    }
//	
//	    private static Account findAccount(String ano) {
//	        for (Account account : accountArray) {
//	            if (account != null && account.getAno().equals(ano)) {
//	                return account;
//	            }
//	        }
//	        return null;
//	    }
//	}
}// Chapter6 클래스 end