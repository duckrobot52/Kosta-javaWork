package score.program;

public class ScoreProgram {
//-아래의 요구사항을 바탕으로 성적 프로그램을 작성해주세요. (ver2)

//성적프로그램 ver2
//: 성적프로그램이 계속 반복한다.
//:  1. 성적표구하기     2. 종료 라는 메뉴를 만든다.
//      그리고 그 메뉴에 따라 기능을 실행한다.

	
//성적구하는 기능을 담당하는 클래스 
//1) 국어, 영어, 수학 점수를 인수받아 총점을 구하여
//   총점을 리턴하는 메소드 작성
//   (접근제한자 private)
	private int subject(int a, int b, int c) {
        int kor = a , eng = b , math = c;
		return kor + eng + math;
    }
	
	
//2) 총점과 과목수(int) 를 인수로받아 평균을 구하여
//   평균을 리턴하는 메소드 작성 
//   (접근제한자 private)
private double avg(int a, int b) {
	int total = a;
	int subject = b;
	int avg = a/b;
    return avg;
}
//3) 평균을 인수로 받아 등급을 구하여 등급을 리턴해주는
//    메소드 작성한다(접근제한자 private)
private String score(double i) {//HW_01 -> ex0729.report
    if (i >= 90) {
        return "A";
    } else if (i >= 80) {
        return "B";
    } else if (i >= 70) {
        return "C";
    } else if (i >= 60) {
        return "D";
    } else {
        return "F";
    }
}

///*4) 이름, 국어, 영어, 수학 점수를 인수로 받아
//   총점 , 평균 ,등급 을 구하여 그 결과를 화면에 출력하는
//   메소드를 선언하세요.
//   (접근제한자 public,
//    총점과 평균 , 등급은 이미 만들어진 1) , 2) ,3) 메소드를 호출
//    하여 그 결과를 통해 얻어온다)*/
public void result(String a, int b, int c, int d) {
    String name = a;
    int kor = b;
    int eng = c;
    int math = d;
	int total = this.subject(kor, eng, math);
    double avg = this.avg(total, 3);         
    String score = this.score(avg);            


    System.out.println("이름 : " + name);
    System.out.println("국어 : " + kor + "점");
    System.out.println("영어 : " + eng + "점");
    System.out.println("수학 : " + math + "점");
    System.out.println("총점 : " + total + "점");
    System.out.println("평균 : " + avg + "점");
    System.out.println("등급 : " + score + "등급");
}

}