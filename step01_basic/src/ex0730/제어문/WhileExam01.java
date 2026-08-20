package ex0730.제어문;

public class WhileExam01 {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		//1. 1~ 100가지 한줄로 출력
		int num = 1;
		while(num <=100) {
			System.out.print(num+" ");
			num++;
		}
		System.out.println("\n===========");
		//2. A ~Z 까지 한줄로 출력
		char word = 'A';
		while(word <= 'Z') {
			System.out.print(word+" ");
			word++;
		}
		System.out.println("\n===========");
		//3. 1~ 10 까지  합 구해서 출력
		int sum = 0;
		int num2 = 1;
		while(num2 <= 10) {
			sum+=num2;
			num2++;
		}
		System.out.println("합 : "+sum);
		System.out.println("===========");
		//4. 1 ~ 100 사이의 7의 배수만 출력 
		int num3 = 1;
		while(num3 <=100) {
			num3++;
			if(num3%7==0) {
				System.out.print(num3 + " ");
			}else { 
				System.out.print(""); // 빈칸일 경우 생략가능
			};
		}
		System.out.println("\n===========");
		//5. 100 ~ 1 사이의 5 의 배수만 출력 
		int num4 =100;
		while(num4 > 1) {
			num4--;
			if(num4%5==0) {
				System.out.println(num4);
			};
		}
		
		
//		====================================
		System.out.println("\n===========");
		//1.  1 ~ 100가지 10행 10열로 출력 (while문 안에 while문이용)
		int num5 = 1;
		while(num5 < 100) {
			int num6 = 1;
			while(num6 <10) {
				num6++;
				System.out.print(num5);
			}
			num5++;
			System.out.println();
		}
		//2. 1 ~ 100가지 10행 10열로 출력 (while문 안에  if문이용)
		
		
		//3. 구구단 출력  -  while 문안에 while문이용
		/*
				 * 
				 *  2*1=2  3*1=3 ..... 9*1=9
				 *  2*2=4  3*2=4  4*2=4
				 *  2*3=6
				 *  ..
				 *  
				 *  2*9=18              9*9=81
				 * 
				 * */	
	}
}
