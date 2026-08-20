package ex0807.inertiance;

class Car{
		public String carname;
		public int cost;
		
		protected void printAttributes(){
			System.out.println("carname="+carname+"\tcost="+cost);
		}
}

//Car를 상속받는 EfSonata, Excel, Carnival 3개 클래스 작성	
	//각 클래스에 인수를 받지않는 생성자 작성
	//각 클래스의 생성자의 구현부에서 carname과 cost에 적당한 값 할당
	class EfSonata extends Car{
		int i =10;
		public EfSonata() {
			carname = "EfSonata";
			this.cost = 3500; // 부모에서 객체를 가져올때 this.이 가능하다
		}
	}
	class Excel extends Car{
		public Excel() {
			carname = "Excel";
			super.cost = 4500; // 부모에서 객체를 가져올때 기본 명령어
		}
	}
	class Carnival extends Car{
		public Carnival() {
			super.carname = "Carnival";
			this.cost = 5500;
		}
	}
	
	

public class InheritanceExam{
	//메인메소드에서 
	public static void main(String[] args) {
		//Car, EfSonata, Excel, Carnival 네개의 객체를 생성
		// 각 클래스에서 Car calss에있는 printAttributes()메소드를 호출할수있다.
		Car car = new Car();
		EfSonata efSonata = new EfSonata();
		Excel excel = new Excel();
		Carnival carnival = new Carnival();
	}
					
}

