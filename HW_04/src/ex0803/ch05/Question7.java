package ex0803.ch05;

public class Question7 {
	public static void main(String[] args) {
		//7번
		int[] array = {1, 5, 3, 8, 2};
        int max = array[0];
        int len = array.length;
        for (int i = 1; i < len; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.println("최대값 = " + max);
		}//main end

}// 79 클래스 end
