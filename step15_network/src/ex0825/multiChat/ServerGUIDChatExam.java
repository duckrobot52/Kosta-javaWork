package ex0825.multiChat;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class ServerGUIDChatExam {
	
	List<ClientSkThread> list = new ArrayList<>();
	Socket sk;
	public ServerGUIDChatExam() {
		try(ServerSocket server = new ServerSocket(8002)){
			while(true) {
				System.out.println("Client 접속 대기중입니다.^^");
				sk = server.accept();
				
				ClientSkThread th = new ClientSkThread();
				th.start();
				list.add(th);
				
				System.out.println(sk.getInetAddress()+"님 접속하셨습니다.^^");
				System.out.println("현재 접속 인원 : "+ list.size()+"명\n");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}// 생성자 끝
	
	/**
	 * 모든 client에게 데이터 전송하는 메소드
	 */
	public void sendMessage(String message) {
		for(ClientSkThread th : list) {
			th.pw.println(message);
		}
	}
	
	////////////////////////////////////////////////
	/**
	 * 접속한 클라이언트에게 sk를 Thread로 만들어서 관리
	 */
	class ClientSkThread extends Thread{
		PrintWriter pw;
		BufferedReader br;
		String nickname;
		
		ClientSkThread(){

			try {
				pw = new PrintWriter(sk.getOutputStream(),true);
				br = new BufferedReader(new InputStreamReader(sk.getInputStream()));
				
				
				
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
		@Override
		public void run() {
			//클라이언트가 보내온 내용을 읽어서 접속한 모든 클라이언트에 전송한다.
			try {
				// 닉네임 중복
				while (true) {
					String NameSreach = br.readLine();
					
					boolean isDuplicate = false;
					synchronized (list) {
						for (ClientSkThread client : list) {
							
							if (client != this && NameSreach.equals(client.nickname)) {
								isDuplicate = true;
								break;
							}
						}
					}
					
					if (isDuplicate) {
						pw.println("False"); 
					} else {
						nickname = NameSreach;
						pw.println("True"); 
						break;
					}
			}
			
			
			//이름은 접속한 모든 client 전송한다.
			sendMessage("["+nickname+"]님 입장하셨습니다");
			
			while(true) {
				String inputData = br.readLine();
				sendMessage("["+nickname+"]"+ inputData);
			}
			
			}catch (Exception e) {
				//e.printStackTrace();
				//현재 스레드를 list에 제거한다.
				list.remove(this);
				//남은 클라이언트에게 메시지 전송
				sendMessage("["+nickname+"]님 퇴장 하셨습니다.");
				
				//콘솔에 메시지 출력
				sendMessage("["+nickname+"]님 퇴장 : 현재인원 = "+ list.size());
			}
		}
	}
	//////////////////////////////////////////////////////////////
	
	public static void main(String[] args) {
		new ServerGUIDChatExam();

	}

}
