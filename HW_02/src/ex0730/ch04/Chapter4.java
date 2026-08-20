package ex0730.ch04;

import java.util.Scanner;

public class Chapter4 {
	public static void main(String[] args) {
		
		//Q1 : 2
		//Q2 
//		String grade = "B";
//		
//		int score1 = 0;
//		switch (grade) {
//		case "A":
//			score1 = 100;
//			break;
//		case "B":
//			int result = 100 - 20;
//			score1 = result;
//			break;
//			default:
//				score1 = 60;
//		}
		// 위 코드를 Expression으로 변경
			String grade = "B";
					
			int score2 = switch(grade) {
			case "A" -> 100;
			case "B" -> {
				int result = 100 - 20;
				yield result;
			}
			default -> 60;
			};
			System.out.println("sore2: " + score2);
			
		//Q3 for 문으로 1~100까지 중 3의 배수의 합
			int sum = 0;
			for(int a = 1; a<=100 ; a++){
			if(a%3==0) {
				sum = sum + a;
			}
			System.out.println("총합" + sum);
		}
		//Q4
	        while(true) {
        	 int a = (int)(Math.random() * 6) + 1;
	         int b = (int)(Math.random() * 6) + 1;
        	 if(a + b == 5) {
        		break;
        	}
        	System.out.println("\n"+ "("+ a +","+b + ")");
        }
				
		
		//Q5
        for(int x = 1; x<=10; x++) {
        	for(int y = 1; y<=10; y++) {
        		if ((4 * x) + (5 * y) == 60) {
        			System.out.println("(" + x + ", " + y + ")");
        		}
        	}
        }
		//Q6
        for(int row =1; row<=5 ; row++) {
			for(int col=1; col<=row ; col++) {
				System.out.print("*");
			}
			System.out.println();
		}
        
		//Q7
		Scanner sc = new Scanner(System.in);
		
		
		int in = 0;
		int out = 0;
		while(true) {
		System.out.println("\n------------------------------------- ");
		System.out.println("1.예금 | 2.출금 | 3.잔고 | 4. 종료");
		System.out.println("------------------------------------- ");
		System.out.print("선택>");
		int menuChoice = sc.nextInt();
		
	
		if(menuChoice == 1) {	
			System.out.print("예금액>");
			int money = sc.nextInt();
			in += money;
		}else if (menuChoice == 2) {
			System.out.print("출금액>");
			int money2 = sc.nextInt();
			out += money2;
		}else if (menuChoice == 3) {
			int total = in-out ;
			System.out.print("잔고>" + total);
		}else if (menuChoice == 4) {
			System.out.print("\n프로그램 종료");
			break;
		}
		
		}// while end
		System.out.println();

	}
}

