package ex0803.ch05;

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        // 키보드 입력을 받기 위한 Scanner 객체 생성
        Scanner sc = new Scanner(System.in);
        
        int[] scores = null;
        int student = 0;
        int len = 0; 

        while (true) {
            System.out.println("----------------------------------------------------------");
            System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
            System.out.println("----------------------------------------------------------");
            System.out.print("선택> ");

            int menuChoice = sc.nextInt();

            if (menuChoice == 1) {
                System.out.print("학생수> ");
                student = sc.nextInt();
                scores = new int[student]; 
                len = scores.length; 
            } else if (menuChoice == 2) {
               for (int i = 0; i < len; i++) {
                        System.out.print("scores[" + i + "]> ");
                        scores[i] = sc.nextInt();
                    }
             } else if (menuChoice == 3) {
                for (int i = 0; i < len; i++) {
                        System.out.println("scores[" + i + "]: " + scores[i]);
                 }
            } else if (menuChoice == 4) {
                    int max = 0;
                    int sum = 0;

                    for (int score : scores) {
                        if (score > max) {
                            max = score;
                        }
                        sum += score;
                    }
                    double avg = (double) sum / student;
                    System.out.println("최고 점수: " + max);
                    System.out.println("평균 점수: " + avg);
            } else if (menuChoice == 5) {
                break; 
            } else {
                System.out.println("1~5 사이의 메뉴를 선택하세요.");
            }
        }// while end
        System.out.println("프로그램 종료");
        sc.close();
    }// main end
}// 클래스 end