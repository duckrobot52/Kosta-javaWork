package ex0812;

import java.util.Random;

public class MainApp {
	public static void main(String[] args) {
		System.out.println("Shoppingmall open");
		
		ShoppingMall mall = new ShoppingMall();
		
		//난수발생 전용 클래스
		Random r= new Random();
		r.nextInt(10);
		
		for(int i=0;i<10;i++) {
			//난수발생
			int age= r.nextInt(55)+1;//1~55까지 난수 
			try {
			mall.enter(age);
			}catch (NoKidException e) {
				System.out.println(e.getMessage());
			}
			System.out.println();
		}
		System.out.println("Shoppingmall close");
		
		//예외발생 개수
		System.out.println("예외 개수 = " + NoKidException.count);
	}
}
