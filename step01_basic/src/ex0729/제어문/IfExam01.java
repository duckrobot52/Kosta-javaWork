package ex0729.제어문;

public class IfExam01 {
	public static void main(String[] args) {
		//난수발생
		double nansu = Math.random();
		System.out.println("전 nansu = " + nansu);
		
		//1~10 사이
		nansu = nansu*10 + 1;
		System.out.println("후 nansu = " + nansu);
		
		int converNansu = (int)nansu;
		System.out.println("converNansu = " + converNansu);
		
		// 1. 정수형 변수를 선언하고 적당히 초기화 한다
		int a = (int)(Math.random()*56 + 45); // 45~100 사이의 난수 저장
		
		// 2. 선언한 정수의 값이 짝수이면 짝입니다. 아니면 홀수입니다. 출력
		if(a%2 == 0) { System.out.println(a+"는 짝수");
		}else {
			System.out.println(a+"는 홀수");
		}
	}
}
