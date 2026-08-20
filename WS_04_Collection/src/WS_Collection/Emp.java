package WS_Collection;


//회원정보
public class Emp implements Comparable<Emp>{
		private int accountSeq;
		private String accountNumber;
		private int balance;
		private int userSeq;
		
		public Emp() {}
		public Emp(int accountSeq, String accountNumber, int balance, int userSeq) {
			super();
			this.accountSeq = accountSeq;
			this.accountNumber = accountNumber;
			this.balance = balance;
			this.userSeq = userSeq;
		}

		int getAccountSeq() {
			return accountSeq;
		}

		void setAccountSeq(int accountSeq) {
			this.accountSeq = accountSeq;
		}

		String getAccountNumber() {
			return accountNumber;
		}

		void setAccountNumber(String accountNumber) {
			this.accountNumber = accountNumber;
		}

		int getBalance() {
			return balance;
		}

		void setBalance(int balance) {
			this.balance = balance;
		}

		int getUserSeq() {
			return userSeq;
		}

		void setUserSeq(int userSeq) {
			this.userSeq = userSeq;
		}

		@Override
		public String toString() {
			StringBuilder builder = new StringBuilder();
			builder.append("Emp [accountSeq=");
			builder.append(accountSeq);
			builder.append(", accountNumber=");
			builder.append(accountNumber);
			builder.append(", balance=");
			builder.append(balance);
			builder.append(", userSeq=");
			builder.append(userSeq);
			builder.append("]");
			return builder.toString();
		}
		@Override
		public int compareTo(Emp o) {
			// TODO Auto-generated method stub
			return 0;
		}
		

}