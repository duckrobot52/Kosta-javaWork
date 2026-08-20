package ex0803.array;

class ArrayExam{
	
	//각int,double,char,boolean ,String type별로 총 5개씩 저장하는  배열을 생성하세요
	int [] inArr = new int [5];
	double [] doubleArr = new double [5];
	char [] charArr = new char [5];
	boolean[] booleanArr = new boolean [5];
	String [] strArr = new String[5];
	//메소드 : printArrayValue01	
	//위의 배열들에 자동으로 초기화 된값을 출력하세요
	public void printArrayValue01() {
		System.out.println("01 작동");
		for(int i=0; i<5;i++) {
			System.out.println("inArr["+i+"] =" + inArr[i]);
			System.out.println("doubleArr["+i+"] =" + doubleArr[i]);
			System.out.println("charArr["+i+"] =" + charArr[i]);
			System.out.println("booleanArr["+i+"] =" + booleanArr[i]);
			System.out.println("strArr["+i+"] =" + strArr[i]);
		}
	}// end 01

	//메소드 : printArrayValue02	
	//위의 5개의 배열에서 각각 적당한 값으로 data를 할당하세요.
	public void printArrayValue02() {
		System.out.println("02 작동");
		for (int i = 0; i < 5; i++) {
            this.inArr[i] = i+1;                            
            this.doubleArr[i] = i;
            this.charArr[i] = (char) ('A' + i);     
            this.booleanArr[i] = (i % 2 == 0);  
            this.strArr[i] = "가" + (i + 1);  
        }	 
	}// 02 end
	//메소드 : printArrayValue03	
	//새롭게 할당된값을 출력하세요
	public void printArrayValue03() {
		System.out.println("03 작동");
        for (int i = 0; i < 5; i++) {
            System.out.println("inArr[" + i + "] = " + inArr[i]);
            System.out.println("doubleArr[" + i + "] = " + doubleArr[i]);
            System.out.println("charArr[" + i + "] = " + charArr[i]);
            System.out.println("booleanArr[" + i + "] = " + booleanArr[i]);
            System.out.println("strArr[" + i + "] = " + strArr[i]);
        }
	}// 03 end
	//메인메소드에서
	//ArrayExam의 메소드들을 순서대로 호출하세요.
	public static void main(String[] args) {
		ArrayExam AE = new ArrayExam();
		AE.printArrayValue01();
		AE.printArrayValue02();
		AE.printArrayValue03();
		
	}// main end
}// ArrayExam end