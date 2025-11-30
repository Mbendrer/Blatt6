package h2;

public class H2_main {
	public static void main(String[] args) {

		int[] a = {1,2,3};
		int[] b = {1,2,4};
		
		System.out.println("compareArrays ist: " + compareArrays(a,b));

	}
	
	
	public static boolean compareArrays (int a[], int b[]) {
		
		boolean compareArrays = true;
		
		if (a.length != b.length) {
			return false;
		}
	
		
		for (int i = 0; i < a.length; i++) {
			if (a[i] != b[i]) {
				compareArrays = false;
			}
		}
	
	return compareArrays;
	
		
	
	
	}
}
