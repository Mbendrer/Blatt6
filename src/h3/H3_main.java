package h3;

public class H3_main {
	public static void main(String[] args) {
		
		int[] a = {1,2,2,4};
		int[] b = {4,2,2,0};

		
		System.out.println("compareArraysVal ist: " + compareArraysVal(a,b));

	}
	
	
	
	public static boolean compareArraysVal(int a[], int b[]) {
		
		boolean compareArraysVal = false;
		int counter = 0;
		
		boolean[] used = new boolean[b.length];
			for(int k = 0; k < used.length; k++) {
			used[k] = false;
			}
			
		
			
		if (a.length != b.length) {
			return false;
		}

		
		
		for (int i = 0; i < a.length; i ++ ) {
			for (int m = 0; m < b.length; m ++) {
				if (a[i] == b[m] && used[m]== false) {
					used[m] = true;
					counter = counter + 1;
					break;
				}				
			}
		}
		
		
		
		if (counter == a.length) {
			compareArraysVal = true;
		}
		
		
		System.out.println("counter ist: " + counter);
		
		return compareArraysVal;
		

		
		
	}
}
