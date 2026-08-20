package score.program;

import java.util.Scanner;
  
public class ScoreEnter {

	public static void main(String[] args) {
    	//메인 메소드를 가지고 있는 클래스는 따로 만든다.
    	//- 메인메소드안에서 메뉴를 출력하고 메뉴 선택(1. 성적표구하기     2. 종료 )에 따라 
    	//   성적표를 구하거나 종료를한다.
    	//* 1번 메뉴를 선택하면 이름, 국어,영어,수학 점수를 키보드로 입력받는다.
    	//
    	// 2번 메뉴를 선택하면 프로그램을 종료한다.
        Scanner sc = new Scanner(System.in);
        
        ScoreProgram Program = new ScoreProgram();

        while(true) {
    		System.out.println("1.성적표구하기       2.종료");
    		System.out.print("메뉴선택 > ");
    		int menuChoice = sc.nextInt();

    		if(menuChoice == 1) {
    			System.out.print("이름은?");
    			String name = sc.next();
    			
    			System.out.print("국어점수 입력?");
    			int kor = sc.nextInt();
    			
    			System.out.print("영어점수 입력?");
    			int eng = sc.nextInt();

                System.out.print("수학점수 입력?");
                int math = sc.nextInt();

                Program.result(name, kor, eng, math);

            } else if (menuChoice == 2) {
                System.out.println("성적 프로그램을 종료합니다.");
                break; 
            }else {
    			System.out.println("메뉴는 1~2만 입력하세요");
    		}
        }//while end 

    }//main end
}// pulic class end
