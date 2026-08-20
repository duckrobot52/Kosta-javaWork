package ex0730.scanner;

import java.util.Scanner;

public class ScannerExam {
	public static void main(String[] args) {
		
		// 키보드 입력받기
		Scanner sc = new Scanner(System.in);// 단축키 : ctrl + shift + O
		
		
		while(true) {
		System.out.println("1.성적표       2.종료");
		System.out.print("메뉴선택 > ");
		int menuChoice = sc.nextInt();
		
		if(menuChoice == 1) {
			System.out.print("이름은?");
			String name = sc.next();
			
			System.out.print("국어점수 입력?");
			int kor = sc.nextInt();
			
			System.out.print("영어점수 입력?");
			int eng = sc.nextInt();
			
			System.out.println("이름은 = " + name);
			System.out.println("국어점수 = " + kor);
			System.out.println("영어점수 = " + eng);
			System.out.println("총합 : " + (kor+eng));
		}else if (menuChoice == 2) {
			break;
		}else {
			System.out.println("메뉴는 1~2만 입력하세요");
		}
		
		}
		System.out.println();

	}
}
