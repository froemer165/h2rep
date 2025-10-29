package h2;

public class H2_main {
	
	public static void main(String[] args) {
		
		int i = 10;
		int j = 20;
		int k = 30;
		int min;
		int max;
		i = min;
		
		if (j < min) {
			min = j;
		}
		if (k < min) {
			min = k;
		}
		k = max;
		
		if (j > max) {
			j = max;
		}
		if (i > max) {
			i = max;
		}
		
		System.out.println("Der Maximalwert lautet:" + max);
		System.out.println("Der Minimalwert lautet:" + min);
		
		
	}

}
