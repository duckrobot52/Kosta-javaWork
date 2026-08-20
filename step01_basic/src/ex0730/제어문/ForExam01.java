package ex0730.제어문;

public class ForExam01 {
	public static void main(String[] args) {
		/*for( 초기화  ; 조건식  ; 증감식  ){
			  실행문장;
			} for문 구조 */
		//1. 1~ 100가지 한줄로 출력
		for(int a = 1; a<=100 ; a++) {
			System.out.print(a+ " ");
		}
		System.out.println("\n");
		//2. A ~Z 까지 한줄로 출력
		for(char a = 'A'; a<='Z' ; a++) {
			System.out.print(a+" ");
		}
		System.out.println("\n");
		//3. 1~ 10 까지  합 구해서 출력
		int sum = 0;
		for(int a = 1; a<=10 ; a++) {
			sum += a;
		}
		System.out.println("합 " + sum);
		
		System.out.println("\n");
		//4. 1 ~ 100 사이의 7의 배수만 출력 
		for(int a = 1; a<=100 ; a++){
			if(a%7==0) {
				System.out.print(a + " ");
			}else { 
				System.out.print(""); // 빈칸일 경우 생략가능
			}
			
		//5. 100 ~ 1 사이의 5 의 배수만 출력
		for(int A = 100 ; A>=1 ; A--) {
			if(A%5==0) {
				System.out.print(A+" ");
			}
		}
		}
	}
}
