package h1;

public class H1_Main {

	public static void main(String[] args) {
		int zone= 5;
		double price = 4.5;
		
		switch (zone) {
		case 1:
		price = 2;
		break;
		case 2:
			price = 2.35;
		break;
		case 3: 
		case 4: 
			price = 2.85;
		break;
		case 5:
			price = 3.55;
		break;
		default:
			price = 4;
		break;
		
		

	}
		System.out.println("Der Preis beträgt " + price + " Euro");
	}
}
