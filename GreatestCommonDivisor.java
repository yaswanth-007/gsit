package assignments;

public class GreatestCommonDivisor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=24;
		int num2=36;
		int gcd=1;
		int i=1;
		while(i<=num1 && i<=num2) {
			if(num1%i==0 && num2%i==0) {
				gcd=i;
			}
			i++;
		}
		System.out.println(gcd);

	}

}
