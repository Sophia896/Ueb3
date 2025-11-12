package h2;

public class H2_Main {

	public static void main(String[] args) {
		boolean x= true, y= false, a = true, b= false, c= true;
		int input = 10;
		 if ( input == 10 || input == 11) {
			 x = true;
		 } else {
			 x = false;
		 } if ( input == 11 || input == 1) {
			 y = true ;
		 } else {
			 y = false; 
		 }
		 boolean E1= x;
		 boolean E2 = y;
		 boolean E3 = (x != y);
		 
		 a = (E1 && E2);
		 b = ( E1 || E3);

	 if ( x && y) {
		c = false;
	} else if (x && !y) {
		c = true;
	} else if ( !x && y) {
		c = false;
	} else {
		c = true;
	}
	 
	 System.out.println(", x= "+ x + ", y= " + y+  ", a= "  +a+  ", b= " + b+ ", c= " + c);
	}
}
