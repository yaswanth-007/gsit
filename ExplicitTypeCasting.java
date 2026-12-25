package assignments;
import java.util.Scanner;

public class ExplicitTypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter a decimal number: ");
		double phoneno=scanner.nextDouble();
		int num=(int)phoneno;
		System.out.println("Original value: "+phoneno);
		System.out.println("Converted integer value: "+num);

	}

}
