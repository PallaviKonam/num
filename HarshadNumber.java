

public class HarshadNumber {
	public static void main(String[]args) {
		int a=18;
		int temp=a;
		int sum=0;
		while(temp>0) {
			int digit=temp%10;
			sum=sum+digit;
			temp=temp/10;
		}
		if(a%sum==0) {
			System.out.println(a+"is not a harshad number");
		}else {
			System.out.println(a+"is a harshad number");
		}
		
	}

}
