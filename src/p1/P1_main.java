package p1;

public class P1_main {
	public static void main(String[] args) {
		
	
		
		System.out.println(squared(8));	
		
	}
	
	
	
	public static int squared(int a) {
		
		
		return (a+1) * (a+1);

	}
	
	
	
}

// public= überall sichtabr (in jedem paket/klasse)
// static= Gehört zur klasse nicht zu einem objekt. 
	//man kann sie aufrufen ohne ein objekt anzulegen


//ODER SO 
//
//public static void main(String[] args) {
//int a = 8;
//
//System.out.println(squared(a));	
//
//}
//
//
//
//public static int squared(int a) {
//
//a = (a+1) * (a+1);
//
//return a;
//
//}
//
//
//
//}