package ex0730.report;

public class Pdf15 {
	public static void main(String[] args) {
		 for(int row =1; row<=5 ; row++) {
				for(int col=1; col<=row ; col++) {
					System.out.print("⭐");
				}
				System.out.println();
			}
		 System.out.println("*****************************************");
		 for(int row =5; row<=5 ; row--) {
				for(int col=1; col<=row ; col++) {
					System.out.print("⭐");
				}
				System.out.println();
			}
		 System.out.println("*****************************************");
	        for (int row = 1; row <= 5; row++) {
	            for (int space = 1; space <= 5 - row; space++) {
	                System.out.print("   ");
	            }
	            for (int col = 1; col <= row; col++) {
	                System.out.print("⭐");
	            }
	            System.out.println();
	        }
	        System.out.println("*****************************************");
	        for (int row = 5; row >= 1; row--) {
	            for (int space = 1; space <= 5 - row; space++) {
	                System.out.print("   "); 
	            }
	            for (int col = 1; col <= row; col++) {
	                System.out.print("⭐");
	            }
	            System.out.println();
	        }
	}
}
