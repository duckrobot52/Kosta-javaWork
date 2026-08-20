package book;

// 4번 문제  답 2번
// 5번 문제 답 3번

public class Chpater5 {
	public static void main(String[] args) {
		int[][] array = { // 6번 실행 결과
				{ 95, 86 }, 
				{ 83, 92, 96 }, 
				{ 78, 83, 93, 87, 88 } 
			};
		System.out.println(array.length);// 배열의 행 수 3
		System.out.println(array[2].length);// 2번 행의 열 수 5

		// 8번 문제 전체 합과 평균 구하기
		int sum = 0;
		int count = 0;
		double avg = 0.0;

		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {

				sum = sum + array[i][j];

				count = count + 1;
			}
		}
		avg = (double) sum / count;

		System.out.println("전체 합: " + sum);
		System.out.println("전체 개수: " + count);
		System.out.println("평균: " + avg);
	}

}
