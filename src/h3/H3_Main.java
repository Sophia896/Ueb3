package h3;

public class H3_Main {

	public static void main(String[] args) {
	float celsiusFloat= 24.467f, fahrenheitFloat= 104.245f;
	double celsiusDouble= 24.467, fahrenheitDouble = 104.245;
	
	fahrenheitFloat= celsiusFloat * 9f/5f + 32f;
	System.out.println(fahrenheitFloat);
	
	fahrenheitDouble = celsiusDouble * 9d/5d + 32d;
	System.out.println(fahrenheitDouble);
	

	}

}
