package ex0804.array;

//ObjectInArray.java

class ObjectOne {
	public int a;
}

public class ObjectInArray {
	// 메인 메소드에서
	public static void main(String[] args) {
		// ObjectOne 타입을 5개 까지 저장하는 배열을 선언하고
		ObjectOne[] arr = new ObjectOne[5];// 배열 생성

		// 5개의 ObjectOne객체를 생성하세요.
		for (int i = 0; i < arr.length; i++) {
			System.out.print("생성전 : " + arr[i] + "\t");

			arr[i] = new ObjectOne();

			// 각 객체가 갖고있는 전역변수 출력
			System.out.print("생성후 : " + arr[i] + "\t");
			// 각 객체의 주소값 출력

			arr[i].a = i + 1;

			System.out.println("후 : arr[" + i + "].a=" + arr[i].a + "\n");
		}

	}

}
