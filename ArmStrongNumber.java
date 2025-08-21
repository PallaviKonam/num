

public class ArmStrongNumber {
	public static void main(String[]args) {
	     int num=153;
	     int sum=0;
	     int i=num;
	     for(;i>0;i++) {
	    	 int rem=i%10;
	    	 sum=sum+rem*rem*rem;
	     }String reslut=(num==sum)? "ArmStrong":"is notArmStrong";
	      System.out.println("154" + reslut);
	}
}
