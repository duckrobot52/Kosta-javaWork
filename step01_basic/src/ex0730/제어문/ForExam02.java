package ex0730.제어문;

public class ForExam02 {
	public static void main(String[] args) {
		System.out.println("====================");
		//1.  1 ~ 100가지 10행 10열로 출력 (for문 안에 for문이용)
		int num= 1;
		for(int a = 1; a<=10 ; a+=1) {
			for(int b = 1 ; b<=10 ; b++) {
				System.out.print( (num++) +" ");
			}
			System.out.println(" ");
		} 
		System.out.println("===================");
		//1-2 a와b만으로 만들기
		for(int a = 1; a<100 ; a+=10) {
			for(int b = 0 ; b<10 ; b++) {
				System.out.print( (b+a) +" ");
			}
			System.out.println(" ");
		}
		System.out.println("===================");
//		//2. 1 ~ 100가지 10행 10열로 출력 (for문 안에  if문이용)
//		int num2 = 1;
//		for(int a = 1 ; a<= 100 ; a++) {
//			System.out.print(num2++ + " ");
//			if(num2%10 == 1) {
//				System.out.println("\n");
//		}

		//3. 구구단 출력  -  for 문안에 for문이용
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
			
			for(int row =1; row<=9 ; row++) {
				for(int col=2; col<=9 ; col++) {
					System.out.print(col + "*" + row + "=" +(col*row) + "\t");
				}
				System.out.println();
			}
				
			}
		}

