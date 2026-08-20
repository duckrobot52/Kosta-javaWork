package ex0803.array;

class ArrayValue{
	//정수형 10개 저장하는 배열선언(선언과 동시에 임의값 지정)
	int arr [] = {1,2,3,4,5,6,7,8,9,10};


   /*printArrayvalue 메소드작성
       => 메소드 안에서 위에 선언된 배열방의 값을 출력한다.
   	*/			
	public int printArrayvalue() {
	for(int i=0; i<10;i++) {
			System.out.println("arr["+i+"] =" + arr[i]);
			
		}
		return 0;
	}
}//ArrayValue end
/////////////////////////////////////////////////
class ArrayValueExam{
	public static void main(String args []){
		System.out.println("메인 메소드 출력");
        // ArrayValue에 있는 printArrayvalue메소드 호출
		ArrayValue result = new ArrayValue();
		int result2 = result.printArrayvalue();
		System.out.println(result2);
	}
}// main end
