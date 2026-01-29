package methodOverriding;

public class KotakBank extends AxisBank {

	public void homeLoanRate() {
		System.out.println("Kotak Bank home loan rate is 7%");
	}
	public static void main(String[] args) {
		AxisBank obj1 = new AxisBank();
		obj1.homeLoanRate();
		KotakBank obj2 = new KotakBank();
		obj2.homeLoanRate();
	}

}
