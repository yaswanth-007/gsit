package day2;

public class Program9_factofnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=7;
		int fact=1;
		int i=1;
		while(i<=num) {
				fact=fact*i;
				if(i<num)
					System.out.print(i+"*");
				else
					System.out.print(i);
				i++;
		}
		System.out.println("="+fact);

	}

}
