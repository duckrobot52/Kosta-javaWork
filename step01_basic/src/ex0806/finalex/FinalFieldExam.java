package ex0806.finalex;

/**
 * final 필드는 반드시 초기화 필수!
 *   -> 초기화를 하는 방법
 *   	1) 직접 명시적 초기화
 *   	2) 생성자를 안에서 초기화
 *   static final 필드는 상수이다.
 *   	1) 직접명시적초기화, 생성안에서 초기화 못함. static 블럭에서 초기화 가능
 *   
 */



public class FinalFieldExam {
	int i;
//	final int j = 100;// final는 값 변경불가인 고정값이 된다.
	final int j;
	
//	static final int k=20; // 상수이다. = constant
//	static final int k;
	static final int PRODUCT_PRICE;// final의 변수명은 모두 대문자로 작성을 하고 단어조합이면 언더바추가
	
	static {
//		k=40;
		PRODUCT_PRICE=40;
	}
	
	public FinalFieldExam() {
		j=50;
	}
	public FinalFieldExam(int j) {
		this.j=j;
		
	}
	
	public static void main(String[] args) {
		FinalFieldExam fe = new FinalFieldExam();
		FinalFieldExam fe2 = new FinalFieldExam(100);
		
		fe.i=5;//값변경
//		fe.j =5;//The final field FinalFieldExam.j cannot be assigned
	}
	
}
