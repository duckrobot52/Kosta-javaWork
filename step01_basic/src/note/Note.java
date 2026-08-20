package note;

public class Note {

	public static void main(String[] args) {
		for(int a= 1; a<=5 ; a++){
			for(int b = a; b<5 ;b++){// 조건식에서 1씩 줄일 수 있는 변수는 없다
								 // 초기화에서 바깥 for문에 a 값을 넣으면 1씩 추가되면서 출력수가 줄어들 것이다
			System.out.print("  ");
			}
			for(int k = 1; k<=a ;k++){// 조건식에서 1씩 추가를 할 수 있는 변수는 없다
									// 조건식에서도 a값을 넣으면 1씩 추가되면서 출력수가 늘어난다 
			System.out.print("⭐");
			}
			System.out.println();
		}

	}

}
