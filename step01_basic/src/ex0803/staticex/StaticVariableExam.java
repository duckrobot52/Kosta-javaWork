package ex0803.staticex;

class Test{
	int a;
	static int b;
	
	// non-static 메소드안에서는 non-static, static,
	public void aa() {
		System.out.println(a);//0
		System.out.println(this.a);//0
		
		System.out.println(b);//0
		System.out.println(this.b);//0
		System.out.println(Test.b);//0
		
		//메소드 호출
		this.bb();
		bb();
		
		dd();
		this.dd();
		Test.dd();
	}
	public void bb() {
	}
	//static메소드안에서는 static만 접근 가능 this 사용불가
	public static void cc() {
		System.out.println(a);//0
		System.out.println(this.a);//0
		
		System.out.println(b);//0
		System.out.println(this.b);//0
		System.out.println(Test.b);//0
		
		//메소드 호출
				this.bb();
				bb();
				
				dd();
				this.dd();
				Test.dd();
	}
	public static void dd() {
	}
	
	
}

public class StaticVariableExam {

	public static void main(String[] args) {
		System.out.println("**static 변수 ***");
		
		Test t1 = new Test();
		Test t2 = new Test();
		Test t3 = new Test();
		
		System.out.println("t1 =" + t1);
		System.out.println("t2 =" + t2);
		System.out.println("t3 =" + t3);
		
		System.out.println("**non-static (전) 변수 ***");
		System.out.println("t1.a =" + t1.a);
		System.out.println("t2.a =" + t2.a);
		System.out.println("t3.a =" + t3.a);
		
		//값 변경
		t2.a=100;
		System.out.println("**non-static (후) 변수 ***");
		System.out.println("t1.a =" + t1.a);
		System.out.println("t2.a =" + t2.a);
		System.out.println("t3.a =" + t3.a);
		
		System.out.println("**static  변수 ***");
		System.out.println("t1.b =" + t1.b);
		System.out.println("t2.b =" + t2.b);
		System.out.println("t3.b =" + t3.b);
		System.out.println("Test.b = " + Test.b);
		
		//값 변경
		//t2.b=50;
		Test.b = 70;
		System.out.println("**static (후) 변수 ***");
		System.out.println("t1.b =" + t1.b);
		System.out.println("t2.b =" + t2.b);
		System.out.println("t3.b =" + t3.b);
		System.out.println("Test.b = " + Test.b);
	}//메인 메소드 end
	
	/**
	 * 프로젝트가 배포될때 메인메소드보다 먼저 실행되는 영역으로
	 * 주로 DB연결, 네트워크 점검, 초기치데이터 로딩 등..
	 * 프로젝트 전반에 해당하는 configuration세팅하는 과정.
	 */
	static {
		System.out.println("난 메인 메소드보다 먼저 실행됩니다");
	}
	
}// 클래스 end
