package ex0729.report;

public class Pdf03 {
	public static void main(String[] args) {
		String name = "임재열";
		
		//국어, 영어, 수학 점수는 45~100 사이로 난수 발생 해서 저장한다
		int korea = (int)(Math.random() * 56 + 45);
		int english = (int)(Math.random() * 56 + 45);
		int math = (int)(Math.random() * 56 + 45);
		/*학점
        A : 90 ~100사이
        B: 80 ~ 89
        C : 70 ~ 79
        D : 60 ~ 69 
        F : 나머지 점수... 
        위 학점을 if문, switch문 각각해본다*/
		char score='F';
		int total = (korea + english + math);
		double average = (double)(total/3.0); //3.0 으로 하는 것이 좋다
		
			
		if(average >= 90) {
			score = 'A';
		}else if(average >= 80) {
			score = 'B';
		}else if(average >= 70) {
			score = 'C';
		}else if(average >= 60) {
			score = 'D';
		}else {
			score = 'F';
		}
		
		int iaverage = (int)average;
		
		switch(iaverage){
		case 90,91,92,93,94,95,96,97,98,99,100 : score = 'A' ; break;
		case 80,81,82,83,84,85,86,87,88,89 : score = 'B' ; break;
		case 70,71,72,73,74,75,76,77,78,79 : score = 'C' ; break;
		case 60,61,62,63,64,65,66,67,68,69 : score = 'D' ; break;
		default : score = 'F';}
		
		/* 짧은 버전
		char score=switch((int)(avg/10)) {
		case 10,9 -> 'A';
		default -> 'F';
		};*/
		
		//소수점 자리 처리
		System.out.println("전 : average =" + average);
		
		average = (int)(average*100) / 100.0;
		
		System.out.println("후 : average =" + average);
		
		System.out.print("이름 : " + name + "\n국어" + korea + "\n영어" + english + "\n수학" + math + "\n총합 " + total + "점 "+ "\n평균 " + average + "점\n"+ score + " 등급");
	}

}



