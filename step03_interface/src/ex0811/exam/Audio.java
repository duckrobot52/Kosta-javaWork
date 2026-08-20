package ex0811.exam;

public class Audio extends Elec implements ElecFunction {

	private int volumn;

	public Audio() {
	}

	public Audio(int volumn) {
		this.volumn = volumn;
	}

	public Audio(String code, int cost, int volumn) {
		super(code, cost);
		this.volumn = volumn;
	}

	public void start() {
	}

	public void stop() {
	}

	public void display() {
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Audio [=");
		builder.append(super.toSting());
		builder.append("volumn=");
		builder.append(volumn);
		builder.append("]");
		return builder.toString();
	}

}
