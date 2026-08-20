package ex0820_Homework;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ex0820 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		while (true) {

			System.out.println("1. 프로필 저장    2. 프로필 불러오기    3. 종료");
			String choice = scanner.nextLine().trim();

			switch (choice) {
			case "1" -> saveProfile(scanner);
			case "2" -> loadProfile(scanner);
			case "3" -> {
				System.out.println("프로그램을 종료합니다.");
				scanner.close();
				return;
			}

			}
		}
	}

	/**
	 * 1. 프로필 저장
	 */
	private static void saveProfile(Scanner scanner) {
		System.out.print("이름> ");
		String name = scanner.nextLine().trim();

		System.out.print("몸무게> ");
		String weight = scanner.nextLine().trim();

		System.out.print("비밀번호> ");
		String password = scanner.nextLine().trim();

		File file = new File(name + ".txt");

		if (file.exists()) {
			System.out.println("이미 존재하므로 다시 입력하세요.\n");
			return;
		}

		try {
			boolean Created = file.createNewFile();
			if (Created) {

				try (FileWriter writer = new FileWriter(file)) {

					writer.write(weight + ":" + password);
				}
				System.out.println("프로필 저장완료\n");
			}
		} catch (IOException e) {
			System.out.println("파일 생성 또는 쓰기 중 오류가 발생했습니다: " + e.getMessage());
		}
	}

	/**
	 * 2. 프로필 불러오기
	 */
	private static void loadProfile(Scanner scanner) {
		System.out.print("이름> ");
		String name = scanner.nextLine().trim();

		File file = new File(name + ".txt");

		if (!file.exists()) {
			System.out.println(name + "에 해당하는 정보는 없습니다.\n");
			return;
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line = reader.readLine();

			if (line != null) {
				String[] data = line.split(":");
				String weight = data[0];
				String password = data[1];

				System.out.println(name + "님 몸무게는 " + weight + "kg 이고 비번은 " + password + " 입니다.\n");
			}
		} catch (IOException e) {
			System.out.println("파일을 읽는 도중 오류가 발생했습니다: " + e.getMessage());
		}
	}
}