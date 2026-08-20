package ex0811.exam;

public class Tv extends Elec implements ElecFunction {
	private int chnnel;
	
	public Tv() {}
	public Tv(int cost) {}
	public Tv(String code,int cost,int chnnel) {
		super(code,cost);
		this.chnnel = chnnel;
		
		
	}
	@Override
	public void start() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void stop() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void display() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Tv [chnnel=");
		builder.append(chnnel);
		builder.append("]");
		return builder.toString();
	}
	
	
}
