package ex0812;

public class ShoppingMall {
	public void enter(int age)throws NoKidException {
		if(age < 18) {
			//예외 발생시켜라
//			try {
				throw new NoKidException(age +"  NO 성인만 오세요");
//			}catch (NoKidException e) {
//				System.out.println(e.getMessage);
//			}
			
		}else {
			System.out.println(age+"살 님 환영해요");
		}
	}
}
