

public class PerfectNumber {
	public static void main(String[]args) {
		int n=28;
		boolean a=false;
		for(int i=1;i<=n;i++) {
			if(n==i*i) {
				a=true;	
			}
		}
		if(a) {
			System.out.println(n +"is a Perfect Number");
		}else {
			System.out.println(n +"is not a Perfect Number");
		}
	}

}
